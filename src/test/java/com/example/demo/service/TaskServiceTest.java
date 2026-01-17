package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.model.Update;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)  // Test-Reihenfolge
class TaskServiceTest {

    @Autowired
    TaskService service;

    // 1️⃣ Tasks erstellen
    @Test
    @Order(1)
    void createTasks() {
        Task t1 = new Task("Task 1");
        Task t2 = new Task("Task 2");
        Task t3 = new Task("Task 3");

        service.create(t1, t2, t3);

        List<Task> tasks = service.getAllTasks();
        assertEquals(3, tasks.size(), "Es sollten 3 Tasks erstellt sein");
    }

    // 2️⃣ Updates an Tasks anhängen
    @Test
    @Order(2)
    void attachUpdates() {
        service.attachedUpdate(1, new Update("Update für Task 1"));
        service.attachedUpdate(2, new Update("Update für Task 2"));
        service.attachedUpdate(3, new Update("Update für Task 3"));

        List<Task> tasks = service.getAllTasks();
        assertEquals(1, tasks.get(0).getUpdates().size(), "Task 1 sollte 1 Update haben");
        assertEquals(1, tasks.get(1).getUpdates().size(), "Task 2 sollte 1 Update haben");
        assertEquals(1, tasks.get(2).getUpdates().size(), "Task 3 sollte 1 Update haben");
    }
}
