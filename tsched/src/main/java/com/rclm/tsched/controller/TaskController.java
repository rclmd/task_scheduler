package com.rclm.tsched.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rclm.tsched.dto.TaskDto;
import com.rclm.tsched.entity.TaskStatus;
import com.rclm.tsched.service.TaskService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/tasks")
@RequiredArgsConstructor
public class TaskController {
  private final TaskService taskService;

  @PostMapping
  public ResponseEntity<TaskDto>
  saveTask(@RequestHeader("Authorization") String token,
           @RequestBody TaskDto taskDto) {
    return(ResponseEntity.ok(taskService.saveTask(token, taskDto)));
  }

  @GetMapping("/events")
  public ResponseEntity<List<TaskDto>>
  findTasksByTimeInterval(@RequestParam
                          @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
                          LocalDateTime begin,
                          @RequestParam
                          @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
                          LocalDateTime end) {
    return(ResponseEntity.ok(taskService.findTasksByTimeInterval(begin, end)));
  }

  @GetMapping
  public ResponseEntity<List<TaskDto>>
  findTasksByUserEmail(@RequestHeader("Authorization") String token) {
    return(ResponseEntity.ok(taskService.findTasksByUserEmail(token)));
  }

  @DeleteMapping
  public ResponseEntity<Void>
  deleteTaskById(@RequestParam("id") String id) {
    taskService.deleteTaskById(id);
    return(ResponseEntity.ok().build());
  }

  @PatchMapping
  public ResponseEntity<TaskDto>
  updateTaskStatus(@RequestParam("id") String id,
                   @RequestParam("status") TaskStatus taskStatus) {
    return(ResponseEntity.ok(taskService.updateTaskStatus(id, taskStatus)));
  }

  @PutMapping
  public ResponseEntity<TaskDto>
  updateTask(@RequestParam("id") String id,
             @RequestBody TaskDto taskDto) {
    return(ResponseEntity.ok(taskService.updateTask(id, taskDto)));
  }
}
