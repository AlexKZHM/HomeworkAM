package com.example.homework;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.example.homework.dto.UserEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    private KafkaTemplate<String, UserEvent> kafkaTemplate;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                "Пользователь с id=" + id + " не найден"));
        return toDto(user);
    }

    @Transactional
    public UserDto createUser(UserDto dto) {
        validate(dto);
        User user = new User(dto.getName().trim(), dto.getEmail().trim(), dto.getAge());
        User saved = userRepository.save(user);
        kafkaTemplate.send("user-events", new UserEvent("CREATE", saved.getEmail()));
        return toDto(saved);
    }

    @Transactional
    public UserDto updateUser(Long id, UserDto dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                "Пользователь с id=" + id + " не найден"));
        if (dto.getName() != null && !dto.getName().trim().isEmpty()) {
            user.setName(dto.getName().trim());
        }
        if (dto.getEmail() != null && !dto.getEmail().trim().isEmpty()) {
            user.setEmail(dto.getEmail().trim());
        }
        if (dto.getAge() >= 0) {
            user.setAge(dto.getAge());
        }
        return toDto(userRepository.save(user));
    }

    @Transactional
    public void deleteUser(Long id) {
        UserDto user = getUserById(id);
        userRepository.deleteById(id);
        kafkaTemplate.send("user-events", new UserEvent("DELETE", user.getEmail()));
    }

    private void validate(UserDto dto) {
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Имя не может быть пустым");
        }
        if (dto.getEmail() == null || !dto.getEmail().contains("@") || !dto.getEmail().contains(".")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Некорректный email");
        }
        if (dto.getAge() < 0 || dto.getAge() > 120) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Возраст должен быть от 0 до 120");
        }
    }

    private UserDto toDto(User user) {
        return new UserDto(user.getId(), user.getName(), user.getEmail(), user.getAge());
    }
}
