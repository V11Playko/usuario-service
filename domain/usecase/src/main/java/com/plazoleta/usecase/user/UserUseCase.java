package com.plazoleta.usecase.user;

import com.plazoleta.model.exception.DniAlreadyExistsException;
import com.plazoleta.model.exception.EmailAlreadyExistsException;
import com.plazoleta.model.exception.RoleNotFoundException;
import com.plazoleta.model.role.Role;
import com.plazoleta.model.role.gateways.IRolePersistencePort;
import com.plazoleta.model.user.User;
import com.plazoleta.model.user.gateways.IAuthPasswordEncoderPort;
import com.plazoleta.model.user.gateways.IUserPersistencePort;
import com.plazoleta.model.validations.UserValid;
import com.plazoleta.usecase.api.IUserServicePort;

import java.util.List;

import static com.plazoleta.model.role.RolesEnum.ROLE_ADMIN;
import static com.plazoleta.model.role.RolesEnum.ROLE_CLIENT;
import static com.plazoleta.model.role.RolesEnum.ROLE_EMPLOYEE;
import static com.plazoleta.model.role.RolesEnum.ROLE_OWNER;

public class UserUseCase implements IUserServicePort {

    private final IUserPersistencePort userPersistencePort;
    private final IAuthPasswordEncoderPort authPasswordEncoderPort;
    private final IRolePersistencePort rolePersistencePort;

    public UserUseCase(IUserPersistencePort userPersistencePort, IAuthPasswordEncoderPort authPasswordEncoderPort, IRolePersistencePort rolePersistencePort) {
        this.userPersistencePort = userPersistencePort;
        this.authPasswordEncoderPort = authPasswordEncoderPort;
        this.rolePersistencePort = rolePersistencePort;
    }


    @Override
    public void createOwner(User user) {
        Role role = rolePersistencePort.getRoleByName(ROLE_OWNER.name());
        user.setRole(role);

        UserValid.validate(user);
        validateUniqueUser(user);

        user.setPassword(authPasswordEncoderPort.encodePassword(user.getPassword()));
        userPersistencePort.createOwner(user);
    }

    @Override
    public void createAdminIfNotExists(User admin) {
        if (userPersistencePort.existsUserByEmail(admin.getEmail())) {
            return;
        }

        Role adminRole = rolePersistencePort.getRoleByName(ROLE_ADMIN.name());
        if (adminRole == null) {
            throw new RoleNotFoundException();
        }

        admin.setRole(adminRole);
        admin.setPassword(authPasswordEncoderPort.encodePassword(admin.getPassword()));
        userPersistencePort.createOwner(admin);
    }


    @Override
    public List<User> getAllUsers() {
        return userPersistencePort.getAllUsers();
    }

    @Override
    public User getUserByEmail(String email) {
        return userPersistencePort.getUserByEmail(email);
    }

    @Override
    public User getUserById(Long id) {
        return userPersistencePort.getUserById(id);
    }

    @Override
    public void createEmployee(User user) {
        Role role = rolePersistencePort.getRoleByName(ROLE_EMPLOYEE.name());
        user.setRole(role);

        validateUniqueUser(user);

        user.setPassword(authPasswordEncoderPort.encodePassword(user.getPassword()));
        userPersistencePort.createEmployee(user);
    }

    @Override
    public void createClient(User user) {
        Role role = rolePersistencePort.getRoleByName(ROLE_CLIENT.name());
        user.setRole(role);

        validateUniqueUser(user);

        user.setPassword(authPasswordEncoderPort.encodePassword(user.getPassword()));
        userPersistencePort.createClient(user);
    }

    private void validateUniqueUser(User user) {
        if (userPersistencePort.existsUserByEmail(user.getEmail())) {
            throw new EmailAlreadyExistsException();
        }
        if (userPersistencePort.existsUserByDniNumber(user.getDniNumber())) {
            throw new DniAlreadyExistsException();
        }
    }
}
