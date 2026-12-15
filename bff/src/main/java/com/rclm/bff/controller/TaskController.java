package com.rclm.bff.controller;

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

import com.rclm.bff.domain.dto.TaskDto;
import com.rclm.bff.domain.enums.TaskStatus;
import com.rclm.bff.security.SecurityConfig;
import com.rclm.bff.service.TaskService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
@Tag(name = "task", description = "Task creator for user")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class TaskController {
  private final TaskService taskService;

  @PostMapping
  @Operation(summary = "Create Task", description = "Create task.")
  @ApiResponse(responseCode = "200", description = "Task created.")
  @ApiResponse(responseCode = "401", description = "User not authorized.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<TaskDto>
  saveTask(@RequestHeader(value = "Authorization", required = false) String token,
           @RequestBody TaskDto taskDto) {
    return(ResponseEntity.ok(taskService.saveTask(token, taskDto)));
  }

  @GetMapping("/events")
  @Operation(summary = "Find All Tasks Between A Time Interval", description = "Find all tasks by between a time interval.")
  @ApiResponse(responseCode = "200", description = "Tasks found.")
  @ApiResponse(responseCode = "401", description = "User not authorized.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<List<TaskDto>>
  findTasksByTimeInterval(@RequestHeader(value = "Authorization", required = false) String token,
                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime begin,
                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
    return(ResponseEntity.ok(taskService.findTasksByTimeInterval(token, begin, end)));
  }

  @GetMapping
  @Operation(summary = "Find All Tasks From User", description = "Find all tasks from user by it's email.")
  @ApiResponse(responseCode = "200", description = "Tasks found.")
  @ApiResponse(responseCode = "401", description = "User not authorized.")
  @ApiResponse(responseCode = "403", description = "Task not found by email.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<List<TaskDto>>
  findTasksByUserEmail(@RequestHeader(value = "Authorization", required = false) String token) {
    return(ResponseEntity.ok(taskService.findTasksByUserEmail(token)));
  }

  @DeleteMapping
  @Operation(summary = "Delete Task", description = "Delete task.")
  @ApiResponse(responseCode = "200", description = "Task deleted.")
  @ApiResponse(responseCode = "401", description = "User not authorized.")
  @ApiResponse(responseCode = "403", description = "Task not found by id.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<Void>
  deleteTaskById(@RequestHeader(value = "Authorization", required = false) String token,
                 @RequestParam("id") String id) {
    taskService.deleteTaskById(token, id);
    return(ResponseEntity.ok().build());
  }

  @PatchMapping
  @Operation(summary = "Update Task Status", description = "Update task status.")
  @ApiResponse(responseCode = "200", description = "Task updated.")
  @ApiResponse(responseCode = "401", description = "User not authorized.")
  @ApiResponse(responseCode = "403", description = "Task not found by id.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<TaskDto>
  updateTaskStatus(@RequestHeader(value = "Authorization", required = false) String token,
                   @RequestParam("id") String id,
                   @RequestParam("status") TaskStatus taskStatus) {
    return(ResponseEntity.ok(taskService.updateTaskStatus(token, id, taskStatus)));
  }

  @PutMapping
  @Operation(summary = "Update Task", description = "Update task.")
  @ApiResponse(responseCode = "200", description = "Task updated.")
  @ApiResponse(responseCode = "401", description = "User not authorized.")
  @ApiResponse(responseCode = "403", description = "Task not found by id.")
  @ApiResponse(responseCode = "500", description = "Internal Server Error.")
  public ResponseEntity<TaskDto>
  updateTask(@RequestHeader(value = "Authorization", required = false) String token,
             @RequestParam("id") String id,
             @RequestBody TaskDto taskDto) {
    return(ResponseEntity.ok(taskService.updateTask(token, id, taskDto)));
  }
}
