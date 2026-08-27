package com.ali.taskmanager.repository;

import com.ali.taskmanager.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;


public interface ProjectRepo extends JpaRepository<Project, UUID> {
}
