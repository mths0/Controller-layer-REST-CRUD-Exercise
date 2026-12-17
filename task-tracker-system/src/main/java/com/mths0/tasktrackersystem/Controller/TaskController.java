package com.mths0.tasktrackersystem.Controller;

import com.mths0.tasktrackersystem.Api.ApiResponse;
import com.mths0.tasktrackersystem.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    ArrayList<Task> tasks = new ArrayList<>();

    @PostMapping("/create")
    public ApiResponse createTask(@RequestBody Task task) {
        tasks.add(task);
        return new ApiResponse("Task was created successfully");
    }

    @GetMapping("/get")
    public ArrayList<Task> getTasks() {
        return tasks;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateTask(@PathVariable int index, @RequestBody Task task) {
        tasks.set(index, task);
        return new ApiResponse("Task was updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteTask(@PathVariable int index) {
        tasks.remove(index);
        return new ApiResponse("Task was deleted successfully");
    }


    @GetMapping("/search-by-title/{title}")
    public Task searchByTitle(@PathVariable String title) {
        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(title))
                return task;
        }
        return null;
    }

    @PatchMapping("/update-status/{index}/{status}")
    public ApiResponse updateTaskStatus(@PathVariable int index, @PathVariable boolean status) {

        tasks.get(index).setStatus(status);
        return new ApiResponse("Task status was updated successfully");
    }

}
