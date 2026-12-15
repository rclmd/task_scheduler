package com.rclm.tsched.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.rclm.tsched.entity.TaskEntity;
import com.rclm.tsched.entity.TaskStatus;

@Repository
public interface ITaskRepository extends MongoRepository<TaskEntity, String> {
  List<TaskEntity> findByScheduledForBetweenAndStatus(LocalDateTime timeBegin, LocalDateTime timeEnd, TaskStatus taskStatus);
  List<TaskEntity> findByUserEmail(String userEmail);
}
