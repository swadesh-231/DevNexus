package com.devnexus.entity;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Project {
    private Long id;
    private String name;
    private User creator;
    private Boolean isPublic = false;


    private Instant createdAt;
    private Instant updatedAt;
    private Instant deletedAt;
}
