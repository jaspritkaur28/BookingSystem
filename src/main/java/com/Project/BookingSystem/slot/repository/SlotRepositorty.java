package com.Project.BookingSystem.slot.repository;

import com.Project.BookingSystem.slot.entity.SlotEntity;
import jakarta.persistence.LockModeType;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SlotRepositorty  extends JpaRepository<SlotEntity, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @QueryHints({
            @QueryHint(
                    name="jakarta.persistence.lock.timeout",
                    value="5000"
            )
    })
    @Query("""
           select s
           from SlotEntity s
           where s.id = :slotId
           """)
    Optional<SlotEntity> findByIdForUpdate(
            @Param("slotId") Long slotId);
}
