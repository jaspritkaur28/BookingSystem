package com.Project.BookingSystem.booking.mapper;

import com.Project.BookingSystem.booking.dto.BookingResponse;
import com.Project.BookingSystem.booking.entity.BookingEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookingMapper {
    @Mapping(target = "bookingId", source = "bookingId")
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "slotId", source = "slot.id")
    BookingResponse toResponse(BookingEntity booking);

}
