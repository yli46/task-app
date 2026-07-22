package com.example.task_app;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity @Data @NoArgsConstructor @AllArgsConstructor
public class Task {
    @Id @GeneratedValue private Long id;
    @NotBlank(message = "标题不能为空")
    private String title;
    private boolean done;
}