package com.ali.taskmanager.repository;

import com.ali.taskmanager.entity.TeamMembership;
import com.ali.taskmanager.entity.TeamMembershipId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamMembershipRepo extends JpaRepository<TeamMembership, TeamMembershipId> {
}
