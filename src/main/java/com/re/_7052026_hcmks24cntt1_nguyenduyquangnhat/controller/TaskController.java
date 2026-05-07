package com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.controller;

import com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.model.TaskItem;
import com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("")
public class TaskController {
    private TaskService service;

    @Autowired
    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping("/tasks")
    public String getAll(Model model) {
        List<TaskItem> items = service.getAll();
        if (items == null || items.isEmpty()) {
            model.addAttribute("msg", "Chưa có task nào!");
        } else {
            model.addAttribute("taskList", items);
        }

        return "task-list";
    }

    @GetMapping("/add")
    public String getAdd(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    @PostMapping("/add")
    public String addNew(@Valid @ModelAttribute("taskItem") TaskItem item, BindingResult result) {
        if (result.hasErrors()) {
            return "task-form";
        }
        service.add(item);
        return "redirect:/tasks";
    }
}
