package com.devnexus.entity;

import com.devnexus.entity.enums.MessageRole;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatMessage {
    private Long id;
    private ChatSession chatSession;
    private String content;
    @Enumerated(EnumType.STRING)
    private MessageRole role;

    private String toolCalls;
    private Integer tokenUsed;

    private Instant createdAt;
}
