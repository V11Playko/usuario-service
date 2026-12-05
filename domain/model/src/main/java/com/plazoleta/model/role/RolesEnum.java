package com.plazoleta.model.role;

public enum RolesEnum {
    ROLE_ADMIN("System administrator"),
    ROLE_OWNER("Restaurant owner"),
    ROLE_EMPLOYEE("Restaurant employee"),
    ROLE_CLIENT("Restaurant client");

    private final String description;

    RolesEnum(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
