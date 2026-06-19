package com.example.taskmanageback;

import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    TaskDTO toDTO(TaskEntity task);
    List<TaskDTO> toDTOs(List<TaskEntity> tasks);
    TaskEntity toModel(TaskDTO dto);
}
