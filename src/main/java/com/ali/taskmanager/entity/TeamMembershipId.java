package com.ali.taskmanager.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Embeddable
@EqualsAndHashCode
public class TeamMembershipId implements Serializable {
    private Long teamId;
    private Long userId;
}
