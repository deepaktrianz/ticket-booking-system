package com.example.userService.dto;

import com.example.userService.enums.AgeCategory;
import com.example.userService.enums.Gender;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;


import java.time.LocalDate;
import java.time.Period;

@Data
@Builder
@AllArgsConstructor
public class UserDTO {

    @NotBlank(message = "First Name cannot be empty")
    private String firstName;

    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @NotNull(message = "DOB is required")
    private LocalDate dob;

    @NotBlank(message = "Password is required")
    private String password;

    private AgeCategory ageCategory;

    public void computeAgeCategory() {
        if (dob != null) {
            int age = Period.between(dob, LocalDate.now()).getYears();
            this.ageCategory = AgeCategory.fromAge(age);
        }
    }
}
