package com.devnexus.entity;

import com.devnexus.entity.enums.ProjectRole;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.Instant;

public class ProjectMember {
    private ProjectMemberId projectMemberId;
    private Project project;
    private User user;
    @Enumerated(EnumType.STRING)
    private ProjectRole projectRole;

    private Instant invitedAt;
    private Instant acceptedAt;
    
}
