package com.nishakar.records;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommentRecord {
    private Long id;
    private Integer postId;
    private String name;
    private String email;
    private String body;
}
