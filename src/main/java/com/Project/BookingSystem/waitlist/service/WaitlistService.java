package com.Project.BookingSystem.waitlist.service;

import com.Project.BookingSystem.waitlist.dto.WaitlistResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface WaitlistService {
    void addToWaitList(Long userId,Long SlotId);

    Page<WaitlistResponse> getWaitlistBySlot(Long slotId, Pageable pageable);

    void promoteNextUser(Long slotId);
}
