package com.example.homework;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserDao userDao;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void createUser_withValidData_savesUser() {
        User created = userService.createUser("Alex", "alex@mail.com", 22);

        assertEquals("Alex", created.getName());
        assertEquals("alex@mail.com", created.getEmail());
        assertEquals(22, created.getAge());
        verify(userDao, times(1)).save(any(User.class));
        verifyNoMoreInteractions(userDao);
    }

    @Test
    void createUser_withEmptyName_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> userService.createUser("  ", "alex@mail.com", 22));
        verifyNoInteractions(userDao);
    }

    @Test
    void createUser_withInvalidEmail_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> userService.createUser("Alex", "alex-mail.com", 22));
        verifyNoInteractions(userDao);
    }

    @Test
    void createUser_withAgeOverLimit_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> userService.createUser("Alex", "alex@mail.com", 150));
        verifyNoInteractions(userDao);
    }

    @Test
    void createUser_withNegativeAge_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> userService.createUser("Alex", "alex@mail.com", -5));
        verifyNoInteractions(userDao);
    }

    @Test
    void getUserById_whenUserExists_returnsUser() {
        User user = new User("Alex", "alex@mail.com", 22);
        when(userDao.findById(1L)).thenReturn(user);

        assertEquals(user, userService.getUserById(1L));
    }

    @Test
    void getUserById_whenUserMissing_throwsException() {
        when(userDao.findById(99L)).thenReturn(null);

        assertThrows(NoSuchElementException.class, () -> userService.getUserById(99L));
    }

    @Test
    void updateUser_withNewName_changesOnlyName() {
        User user = new User("Alex", "alex@mail.com", 22);
        when(userDao.findById(1L)).thenReturn(user);

        userService.updateUser(1L, "Maria", null, null);

        assertEquals("Maria", user.getName());
        assertEquals("alex@mail.com", user.getEmail());
        assertEquals(22, user.getAge());
        verify(userDao, times(1)).update(user);
    }

    @Test
    void deleteUser_whenUserExists_deletesUser() {
        User user = new User("Alex", "alex@mail.com", 22);
        when(userDao.findById(1L)).thenReturn(user);

        userService.deleteUser(1L);

        verify(userDao, times(1)).delete(1L);
    }
}
