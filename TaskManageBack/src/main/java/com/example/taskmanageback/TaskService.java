package com.example.taskmanageback;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper mapper;

    public List<TaskDTO> getAllTasks() {
        return mapper.toDTOs(taskRepository.findAll());
    }

    public TaskDTO getTaskById(Long id) {
        return mapper.toDTO(taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Tache introuvable")));
    }

    public TaskDTO createTask(TaskDTO dto) {
        return mapper.toDTO(taskRepository.save(mapper.toModel(dto)));
    }

    public TaskDTO updateTask(Long id, TaskDTO dto) {
        TaskEntity task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tâche introuvable"));

        task.setTitle(dto.getTitle());
        task.setCompleted(dto.isCompleted());

        return mapper.toDTO(taskRepository.save(task));
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
