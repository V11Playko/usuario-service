package com.plazoleta.jpa.adapter;

import com.plazoleta.jpa.entity.UserEntity;
import com.plazoleta.jpa.mapper.IUserEntityMapper;
import com.plazoleta.jpa.repository.IUserRepository;
import com.plazoleta.model.exception.NoDataFoundException;
import com.plazoleta.model.user.User;
import com.plazoleta.model.user.gateways.IUserPersistencePort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class UserJpaAdapter implements IUserPersistencePort {

    private final IUserRepository userRepository;
    private final IUserEntityMapper userEntityMapper;

    @Override
    public void createOwner(User user) {
        userRepository.save(userEntityMapper.toEntity(user));
    }

    @Override
    public List<User> getAllUsers() {
        List<UserEntity> entityList = userRepository.findAll();
        if (entityList.isEmpty()) {
            throw new NoDataFoundException();
        }
        return userEntityMapper.toUserModelList(entityList);
    }

    @Override
    public User getUserByEmail(String email) {
        return userEntityMapper.toUserModel(userRepository.findByEmail(email));
    }

    @Override
    public boolean existsUserByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public boolean existsUserByDniNumber(String dniNumber) {
        return userRepository.existsByDniNumber(dniNumber);
    }

    @Override
    public User getUserById(Long id) {
        return userEntityMapper.toUserModel(
                userRepository.findById(id).orElseThrow(NoDataFoundException::new));
    }

    @Override
    public void createEmployee(User user) {
        userRepository.save(userEntityMapper.toEntity(user));
    }

    @Override
    public void createClient(User user) {
        userRepository.save(userEntityMapper.toEntity(user));
    }


}
