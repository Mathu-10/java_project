package com.kanbanboard.java_project.controller;

import com.kanbanboard.java_project.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/")
    public String viewKanbanBoard(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        return "index";
    }
}
