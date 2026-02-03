package com.example.userService.enums;

public enum AgeCategory {
    CHILD,      // 0-12
    TEEN,       // 13-19
    ADULT,      // 20-59
    SENIOR;

    public static AgeCategory fromAge(int age) {
        if (age >= 0 && age <= 12) return CHILD;
        else if (age >= 13 && age <= 19) return TEEN;
        else if (age >= 20 && age <= 59) return ADULT;
        else return SENIOR;
    }
}
