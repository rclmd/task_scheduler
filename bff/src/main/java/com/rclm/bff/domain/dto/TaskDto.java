package com.rclm.bff.domain.dto;

import java.time.LocalDateTime;

import com.rclm.bff.domain.enums.TaskStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class TaskDto {
  private String        id;
  private String        title;
  private String        description;
  private String        userEmail;
  private TaskStatus    status;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
  private LocalDateTime scheduledFor;
}
