package com.plazoleta.api.config;

public class Constants {

    private Constants() {
        throw new IllegalStateException("Utility class");
    }

    public static final String RESPONSE_MESSAGE_KEY = "message";
    public static final String RESPONSE_ERROR_MESSAGE_KEY = "error";
    public static final String IS_OLDER = "You have to be of legal age";
    public static final String NO_DATA_FOUND = "No data found";
    public static final String BIRTHDATE_IS_NULL = "Birthdate is null";
    public static final String OWNER_IS_A_MINOR = "The owner cannot be a minor.";
    public static final String OWNER_CREATED_MESSAGE = "Owner created successfully";
    public static final String OWNER_UPDATED_MESSAGE = "Owner updated successfully";
    public static final String INVALID_CREDENTIALS_MESSAGE = "Invalid credentials";
    public static final String TOKEN_KEY = "token";
    public static final String UNAUTHORIZED_MESSAGE = "Unauthorized";
    public static final String FORBIDDEN_MESSAGE = "Forbidden";
    public static final String EMPLOYEE_CREATED_MESSAGE = "Employee created successfully";
    public static final String CLIENT_CREATED_MESSAGE = "Client created successfully";
    public static final String EMAIL_ALREADY_EXISTS_MESSAGE = "A user with this email already exists";
    public static final String DNI_ALREADY_EXISTS_MESSAGE = "A user with this DNI number already exists";

}
