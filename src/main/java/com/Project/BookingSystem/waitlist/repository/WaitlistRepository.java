package com.Project.BookingSystem.waitlist.repository;

import com.Project.BookingSystem.common.enums.WaitlistStatus;
import com.Project.BookingSystem.waitlist.entity.WaitlistEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface WaitlistRepository extends JpaRepository<WaitlistEntity, Long> {

    Optional<WaitlistEntity> findFirstBySlotIdAndStatusOrderByPositionAsc(
            Long slotId,
            WaitlistStatus status
    );

    long countBySlotId(Long slotId);

    boolean existsByUserIdAndSlotId(Long userId, Long slotId);

    Page<WaitlistEntity> findBySlotId(
            Long slotId,
            Pageable pageable
    );
}
//public interface WaitlistRepository extends JpaRepository<WaitlistEntity,Long> {
//    @Query("""
//       SELECT w
//       FROM WaitlistEntity w
//       WHERE w.slot.id = :slotId
//         AND w.status = :status
//       ORDER BY w.position ASC
//       """)
//    Optional<WaitlistEntity> findFirstBySlotIdOrderByPositionAsc(@Param("slotId") Long  slotId,@Param("status") WaitlistStatus status);
//    long countBySlotId(Long slotId);
//    boolean existsByUserIdAndSlotId(Long userId, Long slotId);
//    Page<WaitlistEntity> findBySlotId(
//            Long slotId,
//            Pageable pageable
//    );
//
//}
