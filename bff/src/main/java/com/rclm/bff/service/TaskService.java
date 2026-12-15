package com.rclm.bff.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.rclm.bff.client.ITaskClient;
import com.rclm.bff.domain.dto.TaskDto;
import com.rclm.bff.domain.enums.TaskStatus;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class TaskService {
  private final ITaskClient taskClient;

  public TaskDto
  saveTask(String token, TaskDto taskDto) {
    return(taskClient.saveTask(token, taskDto));
  }

  public List<TaskDto>
  findTasksByTimeInterval(String token, LocalDateTime begin, LocalDateTime end) {
    return(taskClient.findTasksByTimeInterval(token, begin, end));
  }

  public List<TaskDto>
  findTasksByUserEmail(String token) {
    return(taskClient.findTasksByUserEmail(token));
  }

  public void
  deleteTaskById(String token, String id) {
    taskClient.deleteTaskById(token, id);
  }

  public TaskDto
  updateTaskStatus(String token, String id, TaskStatus taskStatus) {
    return(taskClient.updateTaskStatus(token, id, taskStatus));
  }

  public TaskDto
  updateTask(String token, String id, TaskDto taskDto) {
    return(taskClient.updateTask(token, id, taskDto));
  }
}
