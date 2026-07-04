package com.Project.BookingSystem.booking.repository;

import com.Project.BookingSystem.booking.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<BookingEntity,Long> {
}
