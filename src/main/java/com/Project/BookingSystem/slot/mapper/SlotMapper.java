package com.Project.BookingSystem.slot.mapper;

import com.Project.BookingSystem.slot.dto.SlotRequest;
import com.Project.BookingSystem.slot.dto.SlotResponse;
import com.Project.BookingSystem.slot.entity.SlotEntity;
import org.aspectj.weaver.patterns.ConcreteCflowPointcut;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SlotMapper {
    SlotEntity toSlotEntity(SlotRequest request);
    SlotResponse toResponse(SlotEntity slotEntity);
}
