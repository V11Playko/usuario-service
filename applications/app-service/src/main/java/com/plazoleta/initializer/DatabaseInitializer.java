package com.plazoleta.initializer;

import com.plazoleta.usecase.api.IRoleServicePort;
import com.plazoleta.usecase.api.IUserServicePort;
import com.plazoleta.model.user.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DatabaseInitializer implements ApplicationRunner {

    private final IRoleServicePort roleServicePort;
    private final IUserServicePort userServicePort;
    private final String adminName;
    private final String adminSurname;
    private final String adminDniNumber;
    private final String adminPhone;
    private final String adminEmail;
    private final String adminPassword;

    public DatabaseInitializer(IRoleServicePort roleServicePort,
                               IUserServicePort userServicePort,
                               @Value("${admin.name}") String adminName,
                               @Value("${admin.surname}") String adminSurname,
                               @Value("${admin.dni-number}") String adminDniNumber,
                               @Value("${admin.phone}") String adminPhone,
                               @Value("${admin.email}") String adminEmail,
                               @Value("${admin.password}") String adminPassword) {
        this.roleServicePort = roleServicePort;
        this.userServicePort = userServicePort;
        this.adminName = adminName;
        this.adminSurname = adminSurname;
        this.adminDniNumber = adminDniNumber;
        this.adminPhone = adminPhone;
        this.adminEmail = adminEmail;
        this.adminPassword = adminPassword;
    }

    @Override
    public void run(ApplicationArguments args) {
        roleServicePort.createMissingRoles();
        userServicePort.createAdminIfNotExists(buildAdmin());
    }

    private User buildAdmin() {
        return new User(null, adminName, adminSurname, adminDniNumber, adminPhone,
                null, adminEmail, adminPassword, null);
    }
}
