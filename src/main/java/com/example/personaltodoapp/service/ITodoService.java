package com.example.personaltodoapp.service;

import com.example.personaltodoapp.model.Todo;

import java.util.List;
import java.util.Optional;

public interface ITodoService {
    List<Todo> getAllTodo();
    void save(Todo todo);
    void deleteById(Long id);
    Optional<Todo> getById(Long id);
}