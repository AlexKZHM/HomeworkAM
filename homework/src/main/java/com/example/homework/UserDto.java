package com.example.homework;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Пользователь")
public class UserDto {

    @Schema(description = "Идентификатор", example = "1")
    private Long id;

    @Schema(description = "Имя", example = "Anna")
    private String name;

    @Schema(description = "Email", example = "anna@mail.com")
    private String email;

    @Schema(description = "Возраст", example = "25")
    private int age;

    public UserDto() {
    }

    public UserDto(Long id, String name, String email, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
