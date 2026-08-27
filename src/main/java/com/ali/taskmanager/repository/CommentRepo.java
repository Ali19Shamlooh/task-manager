package com.ali.taskmanager.repository;

import com.ali.taskmanager.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface CommentRepo extends JpaRepository<Comment, UUID> {
}
