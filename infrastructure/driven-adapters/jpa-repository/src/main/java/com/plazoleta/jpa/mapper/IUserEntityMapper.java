package com.plazoleta.jpa.mapper;

import com.plazoleta.jpa.entity.UserEntity;
import com.plazoleta.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface IUserEntityMapper {

    UserEntity toEntity(User user);
    User toUserModel(UserEntity userEntity);
    List<User> toUserModelList(List<UserEntity> userEntityList);
}
