package com.Project.BookingSystem.slot.controller;

import com.Project.BookingSystem.common.enums.SlotStatus;
import com.Project.BookingSystem.common.response.ApiResponse;
import com.Project.BookingSystem.slot.dto.SlotRequest;
import com.Project.BookingSystem.slot.dto.SlotResponse;
import com.Project.BookingSystem.slot.service.SlotService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.shaded.com.google.protobuf.Api;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/slots")
@RequiredArgsConstructor
public class SlotController {

    private final SlotService slotService;

    @PostMapping
    public ApiResponse<SlotResponse> createSlot(@Valid @RequestBody SlotRequest slotRequest) {
        return ApiResponse.<SlotResponse>builder()
                .success(true)
                .message("slot created successfully")
                .data(slotService.createSlot(slotRequest))
                .build();

    }
    @GetMapping("/{slotId}")
    public ApiResponse<SlotResponse> getSlot(@PathVariable Long slotId) {
        return ApiResponse.<SlotResponse>builder()
                .success(true)
                .message("Slot fetched successfully")
                .data(slotService.getUserBySlotId(slotId))
                .build();
    }

    @GetMapping
    public ApiResponse<Page<SlotResponse>> getAllSlot( @RequestParam(defaultValue = "0") int page,
                                                       @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.<Page<SlotResponse>>builder()
                .success(true)
                .message("Slots fetched successfully")
                .data(slotService.getAllSlots(page, size))
                .build();
    }


    @PatchMapping("/{slotId}/close")
    public ApiResponse<String> closeSlot(@PathVariable Long slotId) {
        slotService.closeSlot(slotId);
        return ApiResponse.<String>builder()
                .success(true)
                .message("Slot closed successfully")
                .data("succss")
                .build();
    }


}
