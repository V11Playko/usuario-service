package com.plazoleta.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequestDto {

    @NotBlank(message = "Field 'email' is required")
    private String email;

    @NotBlank(message = "Field 'password' is required")
    private String password;
}
