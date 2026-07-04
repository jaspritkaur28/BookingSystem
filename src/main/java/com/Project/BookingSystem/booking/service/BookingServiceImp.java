package com.Project.BookingSystem.booking.service;

import com.Project.BookingSystem.booking.dto.BookingRequest;
import com.Project.BookingSystem.booking.dto.BookingResponse;
import com.Project.BookingSystem.booking.entity.BookingEntity;
import com.Project.BookingSystem.booking.event.BookingCancelledEvent;
import com.Project.BookingSystem.booking.event.BookingCreatedEvent;
import com.Project.BookingSystem.booking.kafka.BookingCancelledProducer;
import com.Project.BookingSystem.booking.kafka.BookingEventProducer;
import com.Project.BookingSystem.booking.mapper.BookingMapper;
import com.Project.BookingSystem.booking.repository.BookingRepository;
import com.Project.BookingSystem.common.enums.BookingStatus;
import com.Project.BookingSystem.common.enums.SlotStatus;
import com.Project.BookingSystem.exception.BusinessException;
import com.Project.BookingSystem.exception.ResourceNotFoundException;
import com.Project.BookingSystem.idempotency.IdempotencyService;
import com.Project.BookingSystem.slot.entity.SlotEntity;
import com.Project.BookingSystem.slot.repository.SlotRepositorty;
import com.Project.BookingSystem.user.entity.User;
import com.Project.BookingSystem.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class BookingServiceImp implements BookingService {
   private final UserRepository userRepository;
   private final SlotRepositorty slotRepository;
   private final BookingMapper bookingMapper;
   private final BookingRepository bookingRepository;
   private final BookingEventProducer bookingEventProducer;
   private final BookingCancelledProducer bookingCancelledProducer;
   private final RedissonClient redissonClient;
   private final IdempotencyService idempotencyService;;

    @Override
    @CacheEvict(value = "slots", key = "#bookingRequest.slotId")
    public BookingResponse createBookingService(String idempotencyKey,BookingRequest bookingRequest) {
        BookingResponse cacheResponse = idempotencyService.get(idempotencyKey);
        if(cacheResponse != null){
            log.info("Duplicate request detected. Returning cached response.");
            return cacheResponse;
        }

        RLock lock = redissonClient.getLock(
                "slot-lock:" + bookingRequest.getSlotId()
        );

        lock.lock();
        try {
            User user = userRepository.findById(bookingRequest.getUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with the given id: " + bookingRequest.getUserId()));

            SlotEntity slot = slotRepository.findByIdForUpdate(bookingRequest.getSlotId())
                    .orElseThrow(() -> new ResourceNotFoundException("Slot not found with the given id: " + bookingRequest.getSlotId()));
            if (slot.getStatus() != SlotStatus.OPEN && slot.getStatus() != SlotStatus.AVAILABLE) {
                throw new BusinessException("Slot is not available for the booking");
            }
            if (slot.getBookedCount() >= slot.getCapacity()) {
                throw new BusinessException(
                        "Slot Full. Added to waitlist."
                );
            }

            BookingEntity booking = new BookingEntity();
            booking.setUser(user);
            booking.setSlot(slot);
            booking.setBookingStatus(BookingStatus.CONFIRMED);

            BookingEntity savedBooking = bookingRepository.save(booking);
            slot.setBookedCount(slot.getBookedCount() + 1);
            if (slot.getBookedCount() >= (slot.getCapacity())) {
                slot.setStatus(SlotStatus.FULL);
            }
            BookingCreatedEvent event = new BookingCreatedEvent(
                    savedBooking.getBookingId(),
                    user.getId(),
                    slot.getId()
            );
            bookingEventProducer.publishBookingCreatedEvent(event);
            log.info(
                    "Booking created. UserId={}, SlotId={} ,Status={}",
                    user.getId(),
                    slot.getId(),
                    booking.getBookingStatus()
            );
            BookingResponse bookingResponse = bookingMapper.toResponse(savedBooking);
            idempotencyService.save(idempotencyKey, bookingResponse);
            return bookingResponse;
        }
        finally{
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "booking", key = "#id")
    public BookingResponse getBookingById(Long id) {
        log.info(">>> getBookingById called with {}", id);
        BookingEntity booking= bookingRepository.findById(id)
                .orElseThrow(()-> new  ResourceNotFoundException("Booking not found with id: "+id));

        return bookingMapper.toResponse(booking);
    }

    @Override
    @CacheEvict(value = "booking", key = "#id")
    public void cancelBooking(Long id) {
        BookingEntity booking=bookingRepository.findById(id)
                .orElseThrow(()-> new  ResourceNotFoundException("Booking not found with id: "+id));
        if(booking.getBookingStatus()== BookingStatus.CANCELLED){
            throw new BusinessException("Booking is already cancelled");
        }
        booking.setBookingStatus(BookingStatus.CANCELLED);

        SlotEntity slot=booking.getSlot();
        slot.setBookedCount(slot.getBookedCount()-1);

        if(slot.getBookedCount() >= slot.getCapacity()){
            slot.setStatus(SlotStatus.FULL);
        }else{
            slot.setStatus(SlotStatus.AVAILABLE);
        }
        BookingCancelledEvent event = new BookingCancelledEvent(booking.getBookingId(),booking.getUser().getId(),booking.getSlot().getId());
        bookingCancelledProducer.publishBookingCancelledEvent(event);
      log.info("Booking cancelled. BookingId={}",booking.getBookingId());

    }
}
