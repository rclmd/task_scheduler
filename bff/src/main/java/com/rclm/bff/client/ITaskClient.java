package com.rclm.bff.client;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import com.rclm.bff.domain.dto.TaskDto;
import com.rclm.bff.domain.enums.TaskStatus;

@FeignClient(name = "task-client", url = "${client.task.url}")
public interface ITaskClient {
  @PostMapping
  TaskDto saveTask(
      @RequestHeader("Authorization") String token,
      @RequestBody                    TaskDto taskDto
  );

  @GetMapping("/events")
  List<TaskDto> findTasksByTimeInterval(
      @RequestHeader("Authorization")                                   String token,
      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime begin,
      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end
  );

  @GetMapping
  List<TaskDto> findTasksByUserEmail(
      @RequestHeader("Authorization") String token
  );

  @DeleteMapping
  void deleteTaskById(
      @RequestHeader("Authorization") String token,
      @RequestParam("id")             String id
  );

  @PatchMapping
  TaskDto updateTaskStatus(
      @RequestHeader("Authorization") String token,
      @RequestParam("id")             String id,
      @RequestParam("status")         TaskStatus taskStatus
  );

  @PutMapping
  TaskDto updateTask(
      @RequestHeader("Authorization") String token,
      @RequestParam("id")             String id,
      @RequestBody                    TaskDto taskDto
  );
}
