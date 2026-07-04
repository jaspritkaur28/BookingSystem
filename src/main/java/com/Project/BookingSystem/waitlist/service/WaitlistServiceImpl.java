package com.Project.BookingSystem.waitlist.service;

import com.Project.BookingSystem.booking.entity.BookingEntity;
import com.Project.BookingSystem.booking.repository.BookingRepository;
import com.Project.BookingSystem.common.enums.BookingStatus;
import com.Project.BookingSystem.common.enums.WaitlistStatus;
import com.Project.BookingSystem.exception.BusinessException;
import com.Project.BookingSystem.exception.ResourceNotFoundException;
import com.Project.BookingSystem.slot.entity.SlotEntity;
import com.Project.BookingSystem.slot.repository.SlotRepositorty;
import com.Project.BookingSystem.user.entity.User;
import com.Project.BookingSystem.user.repository.UserRepository;
import com.Project.BookingSystem.waitlist.dto.WaitlistResponse;
import com.Project.BookingSystem.waitlist.entity.WaitlistEntity;
import com.Project.BookingSystem.waitlist.event.WaitlistPromotedEvent;
import com.Project.BookingSystem.waitlist.kafka.WaitlistPromotedProducer;
import com.Project.BookingSystem.waitlist.mapper.WaitlistMapper;
import com.Project.BookingSystem.waitlist.repository.WaitlistRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class WaitlistServiceImpl implements WaitlistService {
    private final WaitlistRepository waitlistRepository;
    private final UserRepository userRepository;
    private final SlotRepositorty slotRepository;
    private final WaitlistMapper waitlistMapper;
    private final BookingRepository bookingRepository;
    private final WaitlistPromotedProducer waitlistPromotedProducer;

    @Override
    public void addToWaitList(Long userId, Long slotId) {
        User user =userRepository.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("User not found user id: "+ userId));

        SlotEntity slot = slotRepository.findById(slotId)
                .orElseThrow(()-> new ResourceNotFoundException("Slot not found SlotId: "+ slotId));
        long count = waitlistRepository.countBySlotId(slotId);

        if(waitlistRepository.existsByUserIdAndSlotId(userId, slotId)){
            throw new BusinessException("User is already in waitlist");
        }
        WaitlistEntity waitlistEntity = new WaitlistEntity();
        waitlistEntity.setUser(user);
        waitlistEntity.setSlot(slot);
        waitlistEntity.setPosition((int)count+1);
        waitlistEntity.setStatus(WaitlistStatus.WAITING);
        waitlistRepository.save(waitlistEntity);
    }

    @Override
    public Page<WaitlistResponse> getWaitlistBySlot(Long slotId, Pageable pageable) {
        return waitlistRepository
                .findBySlotId(slotId, pageable).
                map(waitlistMapper::toWaitlistResponse);
    }

    @Override
    public void promoteNextUser(Long slotId) {
      WaitlistEntity waitlistUser=waitlistRepository.findFirstBySlotIdAndStatusOrderByPositionAsc(slotId,WaitlistStatus.WAITING)
              .orElse(null);
      if(waitlistUser==null) return;

        if(waitlistUser == null){
            log.info("No user found in waitlist for slot {}", slotId);
            return;
        }

        log.info("Found waitlist user {}", waitlistUser.getUser().getId());
        SlotEntity slot=waitlistUser.getSlot();
        BookingEntity booking =new BookingEntity();
        booking.setUser(waitlistUser.getUser());
        booking.setSlot(slot);
        booking.setBookingStatus(BookingStatus.CONFIRMED);

        bookingRepository.save(booking);
        slot.setBookedCount(slot.getBookedCount()+1);
        waitlistUser.setStatus(WaitlistStatus.PROMOTED);
        WaitlistPromotedEvent event =
                new WaitlistPromotedEvent(
                        booking.getBookingId(),
                        waitlistUser.getUser().getId(),
                        slot.getId()
                );

        waitlistPromotedProducer.publish(event);
        waitlistRepository.save(waitlistUser);
    }
}
