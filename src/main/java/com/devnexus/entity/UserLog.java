package com.devnexus.entity;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserLog {
    private Long id;
    private User user;
    private Project project;
    private String action;

    private Integer tokenUsed;
    private Integer duration;

    private String metadata;

    private Instant createdAt;

}
