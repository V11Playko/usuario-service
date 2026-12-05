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

}
