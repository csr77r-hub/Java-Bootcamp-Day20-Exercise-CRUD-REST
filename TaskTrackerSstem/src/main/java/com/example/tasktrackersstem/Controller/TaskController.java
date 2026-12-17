package com.example.tasktrackersstem.Controller;

import com.example.tasktrackersstem.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    ArrayList<Task> tasks = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Task> displayTask() {
        return tasks;
    }

    @PostMapping("/add")
    public String addTask(@RequestBody Task task) {
        tasks.add(task);
        return "Task added successfully.";
    }

    @PutMapping("/update/{index}")
    public String updateTask(@PathVariable int index, @RequestBody Task task) {
        tasks.set(index, task);
        return "Task update successfully.";
    }

    @DeleteMapping("/delete/{index}")
    public String deleteTask(@PathVariable int index) {
        tasks.remove(index);
        return "Task delete successfully.";
    }

    @PutMapping("/change/{id}/{status}")
    public String changeTaskStatus(@PathVariable String id, @PathVariable boolean status) {
        for (Task t : tasks) {
            if (t.getId().equals(id)) {
                t.setStatus(status);
                if (t.isStatus()) {
                    return "Done.";
                } else {
                    return "Not done.";
                }
            }
        }
        return null;
    }

    @GetMapping("/search/{title}")
    public Task searchTitleTask(@PathVariable String title) {
        for (int t = 0; t <= tasks.size(); t++) {
            if (tasks.get(t).getTitle().equalsIgnoreCase(title)) {
                return tasks.get(t);
            }
        }
        return null;
    }
}