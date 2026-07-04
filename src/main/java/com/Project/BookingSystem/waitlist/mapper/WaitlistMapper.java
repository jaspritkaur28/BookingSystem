package com.Project.BookingSystem.waitlist.mapper;

import com.Project.BookingSystem.waitlist.dto.WaitlistResponse;
import com.Project.BookingSystem.waitlist.entity.WaitlistEntity;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface WaitlistMapper {
    @Mapping(source ="user.id", target="userId")
    @Mapping(source="user.name",target="userName")
    WaitlistResponse toWaitlistResponse(WaitlistEntity entity);
}
