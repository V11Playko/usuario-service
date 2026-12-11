package com.plazoleta.usecase.api;

import com.plazoleta.model.user.User;

import java.util.List;

public interface IUserServicePort {

    void createOwner(User user);

    void createAdminIfNotExists(User admin);

    List<User> getAllUsers();

    User getUserByEmail(String email);

    User getUserById(Long id);

    void createEmployee(User user);
    void createClient(User user);
}
