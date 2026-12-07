package com.plazoleta.api.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateEmployeeRequestDto {

    @NotBlank(message = "Field 'name' it's required")
    private String name;
    @NotBlank(message = "Field 'surname' it's required")
    private String surname;

    @Pattern(regexp = "^[0-9]*$", message = "Field 'dniNumber' must be only numbers")
    @NotBlank(message = "Field 'dniNumber' it's required")
    private String dniNumber;

    @Pattern(regexp = "^(?=.{1,13}$)\\+?\\d+$",
            message = "Field 'phone' must have at most 13 characters: digits and an optional leading +")
    @NotBlank(message = "Field 'phone' it's required")
    private String phone;

    @NotBlank(message = "Field 'email' it's required")
    @Email(message = "Field 'email' must be a valid email direction. Enter the format name@example.com")
    private String email;

    @NotBlank(message = "Field 'password' it's required")
    private String password;
}
