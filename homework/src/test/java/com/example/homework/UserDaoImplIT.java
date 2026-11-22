package com.example.homework;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.PostgreSQLContainer;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class UserDaoImplIT {

    private static PostgreSQLContainer<?> postgres;
    private static UserDaoImpl userDao;

    @BeforeAll
    static void setUp() {
        postgres = new PostgreSQLContainer<>("postgres:15")
                .withDatabaseName("homework")
                .withUsername("postgres")
                .withPassword("secret");
        postgres.start();

        Map<String, String> overrides = new HashMap<>();
        overrides.put("hibernate.connection.url", postgres.getJdbcUrl());
        overrides.put("hibernate.connection.username", postgres.getUsername());
        overrides.put("hibernate.connection.password", postgres.getPassword());

        SessionFactory factory = HibernateUtil.buildSessionFactory(overrides);
        userDao = new UserDaoImpl(factory);
    }

    @AfterAll
    static void tearDown() {
        if (postgres != null) {
            postgres.stop();
        }
    }

    @Test
    void saveAndFindById_returnsSavedUser() {
        User user = new User("Test", "test@mail.com", 30);
        userDao.save(user);

        assertNotNull(user.getId());
        assertEquals("Test", userDao.findById(user.getId()).getName());
    }

    @Test
    void findAll_returnsSavedUsers() {
        userDao.save(new User("Maria", "maria@mail.com", 25));

        assertFalse(userDao.findAll().isEmpty());
    }

    @Test
    void update_changesUserName() {
        User user = new User("Old", "old@mail.com", 40);
        userDao.save(user);

        user.setName("New");
        userDao.update(user);

        assertEquals("New", userDao.findById(user.getId()).getName());
    }

    @Test
    void delete_removesUser() {
        User user = new User("Gone", "gone@mail.com", 33);
        userDao.save(user);
        Long id = user.getId();

        userDao.delete(id);

        assertFalse(userDao.findAll().stream().anyMatch(u -> u.getId().equals(id)));
    }
}
