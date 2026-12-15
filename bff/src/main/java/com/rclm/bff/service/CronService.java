package com.rclm.bff.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.rclm.bff.domain.dto.SignInRequest;
import com.rclm.bff.domain.dto.TaskDto;
import com.rclm.bff.domain.enums.TaskStatus;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor 
@Slf4j
public class CronService {
  private final UserService   userService;
  private final TaskService   taskService;
  private final NotifyService notifyService;

  @Value("${cron.email}")
  private String email;
  @Value("${cron.password}")
  private String password;

  @Scheduled(cron = "${cron.time}")
  public void
  findUpcomingTasksAndNotify() {
    log.info("Finding upcoming tasks...");

    String token = signIn(email, password);
    LocalDateTime time0 = LocalDateTime.now();
    LocalDateTime time1 = time0.plusHours(1);

    List<TaskDto> tasks = taskService.findTasksByTimeInterval(token, time0, time1);
    log.info("Tasks found: " + tasks);

    tasks.forEach(task -> {
      notifyService.sendEmail(task);
      log.info("Email sent to '" + task.getUserEmail() + "'");
      taskService.updateTaskStatus(token, task.getId(), TaskStatus.NOTIFIED);
    });

    log.info("Finding upcoming tasks ended.");
  }

  public String
  signIn(String email, String password) {
    return(userService.signIn(SignInRequest.builder().email(email).password(password).build()));
  }
}
