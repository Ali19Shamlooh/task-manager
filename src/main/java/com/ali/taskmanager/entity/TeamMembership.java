package com.ali.taskmanager.entity;

import com.ali.taskmanager.enums.TeamRole;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="team_memberships")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class TeamMembership {
    @EmbeddedId
    private TeamMembershipId membershipId = new TeamMembershipId();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @MapsId("userId")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id")
    @MapsId("teamId")
    private Team team;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TeamRole role;

    @Column(nullable = false, updatable = false)
    private LocalDateTime joinedAt;
    @PrePersist
    protected void onCreate() {
        joinedAt = LocalDateTime.now();
    }
}
