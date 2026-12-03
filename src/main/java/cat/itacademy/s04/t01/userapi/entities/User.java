package cat.itacademy.s04.t01.userapi.entities;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class User {

    @NotNull
    private UUID id = UUID.randomUUID();

    @NonNull
    @NotBlank
    private String name;

    @NonNull
    @Email
    @NotBlank
    private String email;
}
