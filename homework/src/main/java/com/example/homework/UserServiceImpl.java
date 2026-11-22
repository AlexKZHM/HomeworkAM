package com.example.homework;

import java.util.List;
import java.util.NoSuchElementException;

public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public User createUser(String name, String email, int age) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Некорректный email");
        }
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Возраст должен быть от 0 до 120");
        }
        User user = new User(name.trim(), email.trim(), age);
        userDao.save(user);
        return user;
    }

    @Override
    public User getUserById(Long id) {
        User user = userDao.findById(id);
        if (user == null) {
            throw new NoSuchElementException("Пользователь с id=" + id + " не найден");
        }
        return user;
    }

    @Override
    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    @Override
    public User updateUser(Long id, String name, String email, Integer age) {
        User user = getUserById(id);
        if (name != null && !name.trim().isEmpty()) {
            user.setName(name.trim());
        }
        if (email != null && !email.trim().isEmpty()) {
            user.setEmail(email.trim());
        }
        if (age != null) {
            user.setAge(age);
        }
        userDao.update(user);
        return user;
    }

    @Override
    public void deleteUser(Long id) {
        getUserById(id);
        userDao.delete(id);
    }
}
