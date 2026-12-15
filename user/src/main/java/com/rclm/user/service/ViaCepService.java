package com.rclm.user.service;

import org.springframework.stereotype.Service;

import com.rclm.user.client.IViaCepClient;
import com.rclm.user.dto.ViaCepDto;
import com.rclm.user.exception.IllegalArgumentException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ViaCepService {
  private final IViaCepClient viaCepClient;

  public ViaCepDto
  findCepAddress(String cep) {
    return(viaCepClient.findCepAddress(processCep(cep)));
  }

  private String
  processCep(String cep) {
    cep = cep.replace(" ", "").replace("-", "");
    if (!cep.matches("[0-9]+") || cep.length() != 8) {
      throw new IllegalArgumentException("CEP contains invalid characters.");
    }
    return(cep);
  }
}
