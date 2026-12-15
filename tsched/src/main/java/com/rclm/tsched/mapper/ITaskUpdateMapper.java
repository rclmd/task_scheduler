package com.rclm.tsched.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.rclm.tsched.dto.TaskDto;
import com.rclm.tsched.entity.TaskEntity;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ITaskUpdateMapper {
  void updateTask(@MappingTarget TaskEntity taskEntity, TaskDto taskDto);
}
