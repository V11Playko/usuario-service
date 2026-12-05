package com.plazoleta.model.validations;

import com.plazoleta.model.exception.BirthdateNullException;
import com.plazoleta.model.exception.OwnerIsAMinorException;
import com.plazoleta.model.exception.RoleNotFoundException;
import com.plazoleta.model.user.User;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;

import static com.plazoleta.model.role.RolesEnum.ROLE_OWNER;

public class UserValid {

    private static final int LEGAL_AGE=18;
    public UserValid() {}

    public static void validate(User user) {
        if (user.getRole() == null) {throw new RoleNotFoundException();}

        if (!ROLE_OWNER.name().equals(user.getRole().getName())) {
            return;
        }

        LocalDate birthdate = user.getBirthdate();
        if (birthdate == null) {
            throw new BirthdateNullException();
        }

        if (Period.between(birthdate, LocalDate.now()).getYears() < LEGAL_AGE) {
            throw new OwnerIsAMinorException();
        }
    }
}
