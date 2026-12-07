package com.plazoleta.api.mapper;

import com.plazoleta.api.dto.request.UserRequestDto;
import com.plazoleta.api.dto.request.OwnerRequestDto;
import com.plazoleta.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface IUserRequestMapper {
    User toOwner(OwnerRequestDto ownerRequestDto);
    User toUser(UserRequestDto userRequestDto);
}
