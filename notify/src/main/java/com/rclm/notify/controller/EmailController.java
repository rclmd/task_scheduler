package com.rclm.notify.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rclm.notify.dto.TaskDto;
import com.rclm.notify.service.EmailService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/notify")
@RequiredArgsConstructor
public class EmailController {
  private final EmailService emailService;

  @PostMapping
  public ResponseEntity<Void>
  sendEmail(@RequestBody TaskDto taskDto) {
    emailService.sendEmail(taskDto);
    return(ResponseEntity.ok().build());
  }
}
