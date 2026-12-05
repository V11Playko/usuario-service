package com.plazoleta.model.validations;

import com.plazoleta.model.user.User;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;

public class UserValid {

    public static boolean isOlder(User user) {
        String birthdate = String.valueOf(user.getBirthdate());
        try {
            LocalDate date = LocalDate.parse(birthdate);
            LocalDate now = LocalDate.now();
            Period period = Period.between(date, now);
            int age = period.getYears();
            return age >= 18;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
