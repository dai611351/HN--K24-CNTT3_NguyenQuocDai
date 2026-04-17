package org.example.project_base_spring_mvc.Controller;

import org.example.project_base_spring_mvc.Model.TaskItem;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private List<TaskItem> taskList = new ArrayList<>();

    public TaskController() {

        TaskItem t1 = new TaskItem();
        t1.setId(UUID.randomUUID().toString());
        t1.setTitle("Learn Spring MVC");
        t1.setDeadline(LocalDate.now().plusDays(3));
        t1.setPriority("HIGH");

        TaskItem t2 = new TaskItem();
        t2.setId(UUID.randomUUID().toString());
        t2.setTitle("Do assignment");
        t2.setDeadline(LocalDate.now().plusDays(5));
        t2.setPriority("MEDIUM");

        taskList.add(t1);
        taskList.add(t2);
    }

    // Hiển thị danh sách
    @GetMapping
    public String showTasks(Model model) {
        model.addAttribute("tasks", taskList);
        return "task-list";
    }

    // Hiển thị form
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    // Xử lý submit form
    @PostMapping
    public String saveTask(
            @Valid @ModelAttribute("taskItem") TaskItem taskItem,
            BindingResult result
    ) {

        if (result.hasErrors()) {
            return "task-form";
        }

        taskItem.setId(UUID.randomUUID().toString());
        taskList.add(taskItem);

        return "redirect:/tasks";
    }
}