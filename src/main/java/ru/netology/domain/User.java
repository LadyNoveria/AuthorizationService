package ru.netology.domain;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class User {
    @NotBlank
    @NotEmpty
    @NotNull
    @Size(min = 4, max = 20)
    private String user;

    @NotNull
    @Size(min = 4, max = 20)
    private String password;
}
