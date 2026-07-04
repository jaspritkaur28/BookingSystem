package com.Project.BookingSystem.waitlist.dto;

import com.Project.BookingSystem.common.enums.WaitlistStatus;
import lombok.Data;

@Data
public class WaitlistResponse {
    private Long userId;
    private String UserName;
    private Integer position;
    private WaitlistStatus status;
}
