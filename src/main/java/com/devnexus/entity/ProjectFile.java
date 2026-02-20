package com.devnexus.entity;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProjectFile {
    private Long id;
    private Project project;
    private String path;
    private String minIoObjectKey;
    private User createdBy;
    private User updatedBy;

    private Instant createdAt;
    private Instant updatedAt;
}
