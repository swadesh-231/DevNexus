package com.devnexus.entity;

import com.devnexus.entity.enums.PreviewStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Preview {
    private Long id;
    private Project project;
    private String nameSpace;
    private String podName;
    private String previewUrl;

    @Enumerated(EnumType.STRING)
    private PreviewStatus status;

    private Instant startedAt;
    private Instant terminatedAt;

    private Instant createdAt;

}
