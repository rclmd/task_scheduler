package com.rclm.notify.service;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import com.rclm.notify.dto.TaskDto;
import com.rclm.notify.exception.EmailException;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailService {
  private final JavaMailSender javaMailSender;
  private final TemplateEngine templateEngine;

  @Value("${notify.sender.email}")
  public String senderEmail;

  @Value("${notify.sender.name}")
  public String senderName;

  public void
  sendEmail(TaskDto taskDto) {
    try {
      MimeMessage mimeMessage = javaMailSender.createMimeMessage();

      MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true, StandardCharsets.UTF_8.name());
      mimeMessageHelper.setFrom(new InternetAddress(senderEmail, senderName));
      mimeMessageHelper.setTo(InternetAddress.parse(taskDto.getUserEmail()));
      mimeMessageHelper.setSubject("Task Notification");

      Context context = new Context();
      context.setVariable("taskTitle", taskDto.getTitle());
      context.setVariable("taskDescription", taskDto.getDescription());
      context.setVariable("taskScheduledTime", taskDto.getScheduledFor());

      String template = templateEngine.process("notification", context);
      mimeMessageHelper.setText(template, true);

      javaMailSender.send(mimeMessage);
    } catch (MessagingException | UnsupportedEncodingException e) {
      throw new EmailException("Failed to send email.", e.getCause());
    }
  }
}
