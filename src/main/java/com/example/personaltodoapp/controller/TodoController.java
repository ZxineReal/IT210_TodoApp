package com.example.personaltodoapp.controller;

import com.example.personaltodoapp.model.Todo;
import com.example.personaltodoapp.service.ITodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class TodoController {

    private final ITodoService todoService;

    @GetMapping
    public String home(Model model) {
        model.addAttribute("todos", todoService.getAllTodo());
        return "todo-list";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("todo", new Todo());
        return "todo-form";
    }

    @PostMapping("/add")
    public String addTodo(@Valid @ModelAttribute("todo") Todo todo,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "todo-form";
        }

        todoService.save(todo);
        redirectAttributes.addFlashAttribute("message", "Thêm mới todo thành công!");
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable(value = "id") Long id, Model model) {
        Todo todo = todoService.getById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid todo Id:" + id));
        model.addAttribute("todo", todo);
        return "todo-form";
    }

    @PostMapping("/update/{id}")
    public String updateTodo(@PathVariable Long id,
                             @Valid @ModelAttribute("todo") Todo todo,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "todo-form";
        }

        todo.setId(id);
        todoService.save(todo);
        redirectAttributes.addFlashAttribute("message", "Cập nhật todo thành công!");
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            todoService.deleteById(id);
            redirectAttributes.addFlashAttribute("message", "Xóa todo thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", "Xóa todo thất bại!");
        }
        return "redirect:/";
    }
}