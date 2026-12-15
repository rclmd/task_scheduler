package com.rclm.tsched.mapper;

import com.rclm.tsched.dto.TaskDto;
import com.rclm.tsched.entity.TaskEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ITaskMapper {
  TaskEntity entityFromDto(TaskDto taskDto);
  TaskDto    dtoFromEntity(TaskEntity taskEntity);
}
