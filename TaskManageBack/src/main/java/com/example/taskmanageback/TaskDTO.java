package com.example.taskmanageback;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskDTO {

    private Long id;
    private String title;
    private boolean completed;
}
