package com.rclm.bff.service;

import org.springframework.stereotype.Service;

import com.rclm.bff.client.INotifyClient;
import com.rclm.bff.domain.dto.TaskDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class NotifyService {
  private final INotifyClient notifyClient;

  public void
  sendEmail(TaskDto taskDto) {
    notifyClient.sendEmail(taskDto);
  }
}
