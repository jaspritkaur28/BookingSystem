package com.Project.BookingSystem.slot.service;

import com.Project.BookingSystem.slot.dto.SlotRequest;
import com.Project.BookingSystem.slot.dto.SlotResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface SlotService {
   SlotResponse createSlot(SlotRequest slotRequest);

   SlotResponse getUserBySlotId(Long SlotId);
   Page<SlotResponse> getAllSlots(int page, int size);
   void closeSlot(Long slotId);

}
