package com.ali.taskmanager.repository;

import com.ali.taskmanager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface TaskRepo  extends JpaRepository<Task, UUID> {
}
