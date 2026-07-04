package com.Project.BookingSystem.waitlist.entity;

import com.Project.BookingSystem.booking.entity.BookingEntity;
import com.Project.BookingSystem.common.enums.WaitlistStatus;
import com.Project.BookingSystem.audit.BaseEntity;
import com.Project.BookingSystem.slot.entity.SlotEntity;
import com.Project.BookingSystem.user.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Setter
@Getter
@Table(name ="waitlist")
public class WaitlistEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    private User user;
    @ManyToOne(fetch = FetchType.EAGER)
    private SlotEntity slot;

    private Integer position;
    @Enumerated(EnumType.STRING)
    private WaitlistStatus status;

}
