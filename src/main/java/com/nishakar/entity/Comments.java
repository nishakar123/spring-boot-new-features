package com.nishakar.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Comments {

    @Id
    private Long id;
    private Integer postId;
    private String name;
    private String email;
    @Column(length = 1000)
    private String body;
}
