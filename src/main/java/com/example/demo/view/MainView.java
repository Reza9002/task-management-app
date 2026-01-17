package com.example.demo.view;

import com.example.demo.model.Task;
import com.example.demo.service.TaskService;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("/")
public class MainView extends VerticalLayout {

    private final TaskService service;
    private VerticalLayout vlayout = new VerticalLayout();

    public MainView(TaskService service) {
        this.service = service;
        createUI();
        add(vlayout);
    }

    private void createUI() {
        H1 title = new H1("Task Management Tool");

        TextField task1 = new TextField("Task 1");
        TextField task2 = new TextField("Task 2");
        TextField task3 = new TextField("Task 3");

        Button saveButton = new Button("Speichern");
        saveButton.addClickListener(e -> {
            if (task1.isEmpty() && task2.isEmpty() && task3.isEmpty()) {
                Notification.show("Bitte mindestens ein Task ausfüllen!");
                return;
            }

            if (!task1.isEmpty()) service.create(new Task(task1.getValue()));
            if (!task2.isEmpty()) service.create(new Task(task2.getValue()));
            if (!task3.isEmpty()) service.create(new Task(task3.getValue()));

            Notification.show("Tasks gespeichert!");
            UI.getCurrent().navigate("tasks");
        });

        Button navigateButton = new Button("Zur Task-Seite");
        navigateButton.addClickListener(e -> UI.getCurrent().navigate("tasks"));

        HorizontalLayout hl = new HorizontalLayout(saveButton, navigateButton);

        vlayout.add(title, task1, task2, task3, hl);
        vlayout.getStyle().set("padding", "20px");
        vlayout.getStyle().set("max-width", "500px");
    }
}
