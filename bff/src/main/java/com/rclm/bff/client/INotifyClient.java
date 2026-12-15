package com.rclm.bff.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.rclm.bff.domain.dto.TaskDto;

@FeignClient(name = "notify-client", url = "${client.notify.url}")
public interface INotifyClient {
  @PostMapping
  void sendEmail(@RequestBody TaskDto taskDto);
}
