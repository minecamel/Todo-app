package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
public class TaskController {

    private List<Task> tasks = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger();

    // タスク一覧を取得
    @GetMapping("/tasks")
    public List<Task> getTasks() {
        return tasks;
    }

    // タスクを追加
    @PostMapping("/tasks")
    public Task addTask(@RequestBody Task task) {
        // IDをサーバー側で付与
        task.setId(idCounter.incrementAndGet());
        tasks.add(task);
        return task;
    }

    // タスクを削除
    @DeleteMapping("/tasks/{id}")
    public String deleteTask(@PathVariable int id) {
        tasks.removeIf(task -> task.getId() == id);
        return "Task deleted";
    }

    // タスクを完了にする
    @PutMapping("/tasks/{id}/done")
    public Task completeTask(@PathVariable int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setDone(true);
                return task;
            }
        }
        return null;
    }
}
