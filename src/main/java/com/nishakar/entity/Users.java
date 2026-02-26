package com.nishakar.entity;

import com.nishakar.enums.Gender;
import com.nishakar.enums.UserType;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class Users implements Serializable {

    @Serial
    private static final long serialVersionUID = -4320569493279732598L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "user_id")
    private Integer id;

    private String username;

    private String password;

    @Enumerated(EnumType.STRING)
    private UserType userType;

    private String name;

    private String age;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String phone;

    private String email;

    private String address;

    private Boolean isActive;
}
