package com.Project.BookingSystem.slot.entity;

import com.Project.BookingSystem.audit.BaseEntity;
import com.Project.BookingSystem.common.enums.SlotStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="slots")
public class SlotEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate startTime;
    private LocalDate endTime;
    private int capacity;
    private int bookedCount;
    @Enumerated(EnumType.STRING)
    private SlotStatus status;

}
