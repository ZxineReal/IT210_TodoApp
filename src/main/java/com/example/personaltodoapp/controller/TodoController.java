package com.example.personaltodoapp.controller;

import com.example.personaltodoapp.model.Todo;
import com.example.personaltodoapp.service.ITodoService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/todos")
@RequiredArgsConstructor
public class TodoController {

    private final ITodoService todoService;

    private boolean checkSession(HttpSession session) {
        return session.getAttribute("ownerName") != null;
    }

    @GetMapping
    public String home(Model model, HttpSession session) {
        if (!checkSession(session)) {
            return "redirect:/";
        }
        model.addAttribute("todos", todoService.getAllTodo());
        model.addAttribute("ownerName", session.getAttribute("ownerName"));
        return "todo-list";
    }

    @GetMapping("/add")
    public String showForm(Model model, HttpSession session) {
        if (!checkSession(session)) {
            return "redirect:/";
        }
        model.addAttribute("todo", new Todo());
        return "todo-form";
    }

    @PostMapping("/add")
    public String addTodo(@Valid @ModelAttribute("todo") Todo todo,
                          BindingResult result,
                          RedirectAttributes redirectAttributes,
                          HttpSession session) {
        if (!checkSession(session)) {
            return "redirect:/";
        }
        if (result.hasErrors()) {
            return "todo-form";
        }
        todoService.save(todo);
        redirectAttributes.addFlashAttribute("message", "Thêm mới todo thành công!");
        return "redirect:/todos";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable(value = "id") Long id, Model model, HttpSession session) {
        if (!checkSession(session)) {
            return "redirect:/";
        }
        Todo todo = todoService.getById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid todo Id:" + id));
        model.addAttribute("todo", todo);
        return "todo-form";
    }

    @PostMapping("/update/{id}")
    public String updateTodo(@PathVariable Long id,
                             @Valid @ModelAttribute("todo") Todo todo,
                             BindingResult result,
                             RedirectAttributes redirectAttributes,
                             HttpSession session) {
        if (!checkSession(session)) {
            return "redirect:/";
        }
        if (result.hasErrors()) {
            return "todo-form";
        }
        todo.setId(id);
        todoService.save(todo);
        redirectAttributes.addFlashAttribute("message", "Cập nhật todo thành công!");
        return "redirect:/todos";
    }

    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id, RedirectAttributes redirectAttributes, HttpSession session) {
        if (!checkSession(session)) {
            return "redirect:/";
        }
        try {
            todoService.deleteById(id);
            redirectAttributes.addFlashAttribute("message", "Xóa todo thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", "Xóa todo thất bại!");
        }
        return "redirect:/todos";
    }
}