package com.Project.BookingSystem.slot.service;

import com.Project.BookingSystem.common.enums.SlotStatus;
import com.Project.BookingSystem.exception.BusinessException;
import com.Project.BookingSystem.exception.ResourceNotFoundException;
import com.Project.BookingSystem.slot.dto.SlotRequest;
import com.Project.BookingSystem.slot.dto.SlotResponse;
import com.Project.BookingSystem.slot.entity.SlotEntity;
import com.Project.BookingSystem.slot.mapper.SlotMapper;
import com.Project.BookingSystem.slot.repository.SlotRepositorty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.weaver.patterns.ConcreteCflowPointcut;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.ResourceAccessException;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SlotServiceImp implements SlotService {
   private final SlotRepositorty slotRepository;
   private final SlotMapper slotMapper;

    @Override
    @CacheEvict(value = "slots", key = "#bookingRequest.slotId")
    public SlotResponse createSlot(SlotRequest slotRequest) {

        if(slotRequest.getEndTime().isBefore(slotRequest.getStartTime())){
            throw new BusinessException("Slot end time cannot be before start time");
        }
        SlotEntity slot= slotMapper.toSlotEntity(slotRequest);
        slot.setBookedCount(0);
        slot.setStatus(SlotStatus.OPEN);
        SlotEntity slotSave = slotRepository.save(slot);
        log.info("Slot Created Successfully with id: {} ", slotSave.getId());
        log.info("Slot Created Successfully with startTime: {} ", slotSave.getStartTime());
        log.info("Slot Created Successfully with endTime: {} ", slotSave.getEndTime());

        return slotMapper.toResponse(slotSave) ;
    }

    @Override
    @Transactional(readOnly= true)
    @Cacheable(value = "slots", key = "#slotId")
    public SlotResponse getUserBySlotId(Long slotId) {
       SlotEntity slot=slotRepository.findById(slotId)
               .orElseThrow(() -> new ResourceNotFoundException("Slot not found with id: "+slotId));
       return slotMapper.toResponse(slot);
    }

    @Override
    @Transactional(readOnly= true)
    public Page<SlotResponse> getAllSlots(int page, int size) {
       Pageable pageable = PageRequest.of(page, size);
       return slotRepository.findAll(pageable).map(slotMapper::toResponse);
    }

    @Override
    @CacheEvict(value = "slots", key = "#slotId")
    @Transactional
    public void closeSlot(Long slotId) {

        SlotEntity slot=slotRepository.findById(slotId)
                .orElseThrow(()-> new ResourceNotFoundException("Slot not found with id: "+slotId));
        slot.setStatus(SlotStatus.CLOSED);
        log.info("Slot Closed Successfully with id: {}", slotId);

    }
}
