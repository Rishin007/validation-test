package com.example.dto;

import com.example.payload.StartsWithRishin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder

public class UserDto {

    private Long id;
    @NotEmpty(message = "U must supply the first name")
    @StartsWithRishin(message = "Eta amr message re . R ditei hbe...")
    private String firstName;
    @NotEmpty(message = "U should not keep last name empty")
    private String lastName;
    @NotEmpty
    @Email(message = "Email must contain @ character ")
    private String email;
}
