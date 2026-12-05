package com.plazoleta.model.validations;

import com.plazoleta.model.exception.BirthdateNullException;
import com.plazoleta.model.exception.OwnerIsAMinorException;
import com.plazoleta.model.exception.RoleNotFoundException;
import com.plazoleta.model.role.Role;
import com.plazoleta.model.user.User;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UserValidTest {

    private User userWith(String roleName, LocalDate birthdate) {
        User user = new User();
        user.setBirthdate(birthdate);
        if (roleName != null) {
            user.setRole(new Role(1L, roleName, "description"));
        }
        return user;
    }

    @Test
    void validate_shouldPass_whenOwnerIsAdult() {
        User user = userWith("ROLE_OWNER", LocalDate.now().minusYears(30));

        assertDoesNotThrow(() -> UserValid.validate(user));
    }

    @Test
    void validate_shouldPass_whenOwnerTurns18Today() {
        User user = userWith("ROLE_OWNER", LocalDate.now().minusYears(18));

        assertDoesNotThrow(() -> UserValid.validate(user));
    }

    @Test
    void validate_shouldThrowOwnerIsAMinorException_whenOwnerTurns18Tomorrow() {
        User user = userWith("ROLE_OWNER", LocalDate.now().minusYears(18).plusDays(1));

        assertThrows(OwnerIsAMinorException.class, () -> UserValid.validate(user));
    }

    @Test
    void validate_shouldThrowBirthdateNullException_whenOwnerBirthdateIsNull() {
        User user = userWith("ROLE_OWNER", null);

        assertThrows(BirthdateNullException.class, () -> UserValid.validate(user));
    }

    @Test
    void validate_shouldThrowRoleNotFoundException_whenRoleIsNull() {
        User user = userWith(null, LocalDate.now().minusYears(30));

        assertThrows(RoleNotFoundException.class, () -> UserValid.validate(user));
    }

    @Test
    void validate_shouldSkipAgeValidation_whenRoleIsNotOwner() {
        User user = userWith("ROLE_ADMIN", null);

        assertDoesNotThrow(() -> UserValid.validate(user));
    }
}
