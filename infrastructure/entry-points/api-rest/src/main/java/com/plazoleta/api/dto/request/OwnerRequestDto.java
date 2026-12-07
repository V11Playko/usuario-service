package com.plazoleta.api.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class OwnerRequestDto {

    @NotBlank(message = "Field 'name' is required")
    @Pattern(regexp = "^[\\p{L} '-]+$",
            message = "Field 'name' must contain only letters")
    private String name;
    @NotBlank(message = "Field 'surname' is required")
    @Pattern(regexp = "^[\\p{L} '-]+$",
            message = "Field 'surname' must contain only letters")
    private String surname;

    @Pattern(regexp = "^[0-9]*$", message = "Field 'dniNumber' must contain only numbers")
    @NotBlank(message = "Field 'dniNumber' is required")
    private String dniNumber;

    @Pattern(regexp = "^(?=.{1,13}$)\\+?\\d+$",
            message = "Field 'phone' must have at most 13 characters: digits and an optional leading +")
    @NotBlank(message = "Field 'phone' is required")
    private String phone;

    @NotNull(message = "Field 'birthdate' is required")
    @Past(message = "Field 'birthdate' must be a date in the past. Format: yyyy-MM-dd")
    private LocalDate birthdate;

    @NotBlank(message = "Field 'email' is required")
    @Email(message = "Field 'email' must be a valid email address. Example: name@example.com")
    private String email;

    @NotBlank(message = "Field 'password' is required")
    @Size(min = 8, max = 64, message = "Field 'password' must be between 8 and 64 characters")
    private String password;
}
