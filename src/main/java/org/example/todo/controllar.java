package org.example.todo;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
public class controllar {
    public ArrayList<String> tasks = new ArrayList<String>();

    // Add task from user
    @PostMapping("/add")
    public String addTask(@RequestParam String task) {
        tasks.add(task);
        return "Task added: " + task;
    }

    // Get all tasks
    @GetMapping("/todo")
    public String printtask() {
        StringBuilder s = new StringBuilder();
        for (String c : tasks) {
            s.append(c).append("\n");
        }
        return s.toString();
    }

}