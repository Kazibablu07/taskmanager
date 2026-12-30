
package com.kazio.taskmanager.controller;

import com.kazio.taskmanager.model.Task;
import com.kazio.taskmanager.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class HomeController {

    // Keep a reference to our service.
    private final TaskService taskService;

    // Spring provides the TaskService automatically.
    public HomeController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Display all tasks on the homepage.
    @GetMapping("/")
    public String home(Model model) {

        List<Task> tasks = taskService.getAllTasks();

        model.addAttribute("tasks", tasks);

        return "tasks";
    }

    // Receive a new task from the HTML form.
    @PostMapping("/add")
    public String addTask(@RequestParam String title) {

        taskService.addTask(title);

        return "redirect:/";
    }

    // Mark a task as completed.
    @PostMapping("/complete")
    public String completeTask(@RequestParam Long id) {

        taskService.completeTask(id);

        return "redirect:/";
    }

    // Delete a task.
    @PostMapping("/delete")
    public String deleteTask(@RequestParam Long id) {

        taskService.deleteTask(id);

        return "redirect:/";
    }
}
