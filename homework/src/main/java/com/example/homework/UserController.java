package com.example.homework;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Controller", description = "Управление пользователями: создание, просмотр, изменение, удаление")
public class UserController {

    private final UserService userService;
    private final UserModelAssembler assembler;

    public UserController(UserService userService, UserModelAssembler assembler) {
        this.userService = userService;
        this.assembler = assembler;
    }

    @Operation(summary = "Получить всех пользователей")
    @GetMapping
    public CollectionModel<EntityModel<UserDto>> getAll() {
        return assembler.toCollectionModel(userService.getAllUsers());
    }

    @Operation(summary = "Получить пользователя по id")
    @GetMapping("/{id}")
    public EntityModel<UserDto> getById(@PathVariable Long id) {
        return assembler.toModel(userService.getUserById(id));
    }

    @Operation(summary = "Создать пользователя")
    @PostMapping
    public ResponseEntity<EntityModel<UserDto>> create(@RequestBody UserDto dto) {
        EntityModel<UserDto> model = assembler.toModel(userService.createUser(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    @Operation(summary = "Обновить пользователя по id")
    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<UserDto>> update(@PathVariable Long id, @RequestBody UserDto dto) {
        EntityModel<UserDto> model = assembler.toModel(userService.updateUser(id, dto));
        return ResponseEntity.ok(model);
    }

    @Operation(summary = "Удалить пользователя по id")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
