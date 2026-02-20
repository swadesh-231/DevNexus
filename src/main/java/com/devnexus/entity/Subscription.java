package com.devnexus.entity;

import com.devnexus.entity.enums.SubscriptionStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Subscription {
    private Long id;
    private User user;
    private Plan plan;
    @Enumerated(EnumType.STRING)
    private SubscriptionStatus status;


    private String stripe_customer_id;
    private String stripe_subscription_id;

    private Instant current_period_start;
    private Instant current_period_end;
    private Boolean cancelled_at_period = false;


    private Instant created_at;
    private Instant updated_at;

}
