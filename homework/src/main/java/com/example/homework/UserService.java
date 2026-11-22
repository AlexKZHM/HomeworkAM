package com.example.homework;

import java.util.List;

public interface UserService {

    User createUser(String name, String email, int age);

    User getUserById(Long id);

    List<User> getAllUsers();

    User updateUser(Long id, String name, String email, Integer age);

    void deleteUser(Long id);
}
