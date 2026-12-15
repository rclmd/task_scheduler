package com.rclm.tsched.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.rclm.tsched.dto.TaskDto;
import com.rclm.tsched.entity.TaskEntity;
import com.rclm.tsched.entity.TaskStatus;
import com.rclm.tsched.exception.ResourceNotFoundException;
import com.rclm.tsched.mapper.ITaskMapper;
import com.rclm.tsched.mapper.ITaskUpdateMapper;
import com.rclm.tsched.repository.ITaskRepository;
import com.rclm.tsched.security.JwtTokenService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {
  private final ITaskMapper       taskMapper;
  private final ITaskUpdateMapper taskUpdateMapper;
  private final ITaskRepository   taskRepository;
  private final JwtTokenService   jwtTokenService;

  public TaskDto
  saveTask(String token, TaskDto taskDto) {
    String userEmail = jwtTokenService.usernameFromToken(token.substring(7));
    taskDto.setUserEmail(userEmail);
    taskDto.setStatus(TaskStatus.PENDING);
    taskDto.setCreatedAt(LocalDateTime.now());
    return(taskMapper.dtoFromEntity(taskRepository.save(taskMapper.entityFromDto(taskDto))));
  }

  public List<TaskDto>
  findTasksByTimeInterval(LocalDateTime timeBegin, LocalDateTime timeEnd) {
    return(taskRepository.findByScheduledForBetweenAndStatus(timeBegin, timeEnd, TaskStatus.PENDING).stream().map(taskMapper::dtoFromEntity).toList());
  }

  public List<TaskDto>
  findTasksByUserEmail(String token) {
    String userEmail = jwtTokenService.usernameFromToken(token.substring(7));
    return(taskRepository.findByUserEmail(userEmail).stream().map(taskMapper::dtoFromEntity).toList());
  }

  public void
  deleteTaskById(String id) {
    try {
      taskRepository.deleteById(id);
    } catch (ResourceNotFoundException e) {
      throw new ResourceNotFoundException("Couldn't delete task with id: " + id, e.getCause());
    }
  }

  public TaskDto
  updateTaskStatus(String id, TaskStatus taskStatus) {
    try {
      TaskEntity taskEntity = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found by id: " + id));
      taskEntity.setStatus(taskStatus);
      return(taskMapper.dtoFromEntity(taskRepository.save(taskEntity)));
    } catch (ResourceNotFoundException e) {
      throw new ResourceNotFoundException("Couldn't update task's status " + e.getCause());
    }
  }

  public TaskDto
  updateTask(String id, TaskDto taskDto) {
    try {
      TaskEntity taskEntity = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found by id: " + id));
      taskUpdateMapper.updateTask(taskEntity, taskDto);
      return(taskMapper.dtoFromEntity(taskRepository.save(taskEntity)));
    } catch (ResourceNotFoundException e) {
      throw new ResourceNotFoundException("Couldn't update task " + e.getCause());
    }
  }
}
