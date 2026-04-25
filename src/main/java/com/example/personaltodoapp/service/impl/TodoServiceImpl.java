package com.example.personaltodoapp.service.impl;

import com.example.personaltodoapp.model.Todo;
import com.example.personaltodoapp.repository.ITodoRepository;
import com.example.personaltodoapp.service.ITodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements ITodoService {
    private final ITodoRepository todoRepository;
    @Override
    public List<Todo> getAllTodo() {
        return todoRepository.findAll();
    }

    @Override
    public void save(Todo todo) {
        todoRepository.save(todo);
    }
}
