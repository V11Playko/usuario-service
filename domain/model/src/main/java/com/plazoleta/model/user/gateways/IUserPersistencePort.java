package com.plazoleta.model.user.gateways;


import com.plazoleta.model.user.User;

import java.util.List;

public interface IUserPersistencePort {
    void createOwner(User user);
    List<User> getAllUsers();
    User getUserByEmail(String email);
    boolean existsUserByEmail(String email);
    boolean existsUserByDniNumber(String dniNumber);
    User getUserById(Long id);
    void createEmployee(User user);
    void createClient(User user);
}
