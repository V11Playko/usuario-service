package com.plazoleta.api.mapper;

import com.plazoleta.api.dto.request.CreateEmployeeRequestDto;
import com.plazoleta.api.dto.request.UserRequestDto;
import com.plazoleta.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface IUserRequestMapper {
    User toUser(UserRequestDto userRequestDto);
    User toEmployee(CreateEmployeeRequestDto createEmployeeRequestDto);
}
