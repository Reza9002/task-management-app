package com.example.demo.service;

import com.example.demo.dao.TaskDAO;
import com.example.demo.model.Task;
import com.example.demo.model.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TaskService {

    @Autowired
    private TaskDAO taskDAO;

    public void create(Task... tasks){
        Arrays.stream(tasks).forEach(task -> taskDAO.save(task));
    }

    public Task attachedUpdate(int taskId , Update update){
        Task task = taskDAO.findById(taskId).orElse(null);
        if(task == null){
            throw new NoSuchElementException("id not found: " + taskId);
        }
        task.getUpdates().add(update);
        return taskDAO.save(task);
    }

    public List<Task> getAllTasks(){
        return taskDAO.findAll();
    }
}
