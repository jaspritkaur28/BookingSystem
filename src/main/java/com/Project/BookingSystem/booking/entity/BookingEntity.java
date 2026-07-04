package com.Project.BookingSystem.booking.entity;

import com.Project.BookingSystem.common.enums.BookingStatus;
import com.Project.BookingSystem.common.enums.SlotStatus;
import com.Project.BookingSystem.slot.entity.SlotEntity;
import com.Project.BookingSystem.user.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.aspectj.weaver.patterns.ConcreteCflowPointcut;

@Entity
@RequiredArgsConstructor
@Setter
@Getter
@Table(name = "booking")
public class BookingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long bookingId;
    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id")
    private User user;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="slot_id")
    private SlotEntity slot;

}

