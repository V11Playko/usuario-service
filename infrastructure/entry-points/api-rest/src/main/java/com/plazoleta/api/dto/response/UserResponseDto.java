package com.plazoleta.api.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private String phone;
    private RoleResponseDto role;
}
