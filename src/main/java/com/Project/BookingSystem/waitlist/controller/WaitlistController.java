package com.Project.BookingSystem.waitlist.controller;

import com.Project.BookingSystem.common.response.ApiResponse;
import com.Project.BookingSystem.waitlist.dto.WaitlistResponse;
import com.Project.BookingSystem.waitlist.entity.WaitlistEntity;
import com.Project.BookingSystem.waitlist.service.WaitlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/waitlist")
@RequiredArgsConstructor
public class WaitlistController {
    private final WaitlistService waitlistService;


    @PostMapping
    public ApiResponse<String> joinWaitlist(
            @RequestParam Long userId,
            @RequestParam Long slotId
    ) {

        waitlistService.addToWaitList(userId, slotId);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Added to waitlist")
                .data("SUCCESS")
                .build();
    }
    @GetMapping("/{slotId}")
    public ApiResponse<Page<WaitlistResponse>> findAllBySlotId(
            @PathVariable Long slotId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam (defaultValue = "10")int pageSize){

        Pageable pageable = PageRequest.of(page,pageSize);
        return ApiResponse.<Page<WaitlistResponse>>builder()
                .success(true)
                .message("Waitlist fetched successfully")
                .data(waitlistService.getWaitlistBySlot(
                        slotId,
                        pageable
                ))
                .build();
    }
}
