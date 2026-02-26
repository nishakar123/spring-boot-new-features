package com.nishakar.records;

import com.nishakar.enums.Gender;
import com.nishakar.enums.UserType;

public record UserRecords(
    Integer id,
    String username,
    String password,
    UserType userType,
    String name,
    String age,
    Gender gender,
    String phone,
    String email,
    String address,
    Boolean isActive)
{}
