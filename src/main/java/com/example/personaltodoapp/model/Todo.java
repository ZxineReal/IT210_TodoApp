package com.example.personaltodoapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "todos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Content không được để trống")
    @Column(name = "content")
    private String content;

    @NotNull(message = "Due date không được để trống")
    @FutureOrPresent(message = "Due date phải là ngày hiện tại hoặc trong tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "due_date")
    private LocalDate dueDate;

    @NotBlank(message = "Status không được để trống")
    @Column(name = "status")
    private String status;

    @NotBlank(message = "Priority không được để trống")
    @Column(name = "priority")
    private String priority;
}
