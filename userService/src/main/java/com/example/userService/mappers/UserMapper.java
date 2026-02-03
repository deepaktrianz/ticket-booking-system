

package com.example.userService.mappers;

import com.example.userService.dto.UserDTO;
import com.example.userService.models.User;
import com.example.userService.enums.AgeCategory;

import java.time.Period;

public class UserMapper {

    public static User toEntity(UserDTO dto) {
        if (dto == null) return null;

        return User.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .gender(dto.getGender())
                .dateOfBirth(dto.getDob())
                .password(dto.getPassword())
                .build();
    }

    public static UserDTO toDTO(User user) {
        if (user == null) return null;

        AgeCategory ageCategory = null;
        if (user.getDateOfBirth() != null) {
            int age = Period.between(user.getDateOfBirth(), java.time.LocalDate.now()).getYears();
            ageCategory = AgeCategory.fromAge(age);
        }

        return UserDTO.builder()
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .gender(user.getGender())
                .dob(user.getDateOfBirth())
                .password(user.getPassword())
                .ageCategory(ageCategory)
                .build();
    }
}

