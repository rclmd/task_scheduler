package com.rclm.user.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.rclm.user.dto.ViaCepDto;

@FeignClient(name = "viacep-client", url = "${client.viacep.url}")
public interface IViaCepClient {
  @GetMapping("/ws/{cep}/json/")
  ViaCepDto findCepAddress(@PathVariable("cep") String cep);
}
