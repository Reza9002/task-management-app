package com.example.demo.view;

import com.example.demo.model.Task;
import com.example.demo.model.Update;
import com.example.demo.service.TaskService;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

import java.util.List;

@Route("tasks")
public class TaskView extends VerticalLayout {

    private final TaskService service;
    private VerticalLayout vl = new VerticalLayout();

    public TaskView(TaskService service) {
        this.service = service;

        // Button zur Startseite
        Button homeButton = new Button("Zur Startseite");
        homeButton.addClickListener(e -> UI.getCurrent().navigate("/"));
        add(homeButton);

        H2 taskTitle = new H2("Alle Tasks");
        add(taskTitle);

        List<Task> tasks = service.getAllTasks();

        if (tasks != null && !tasks.isEmpty()) {
            for (Task t : tasks) {

                VerticalLayout taskCard = new VerticalLayout();
                taskCard.add(new H2(t.getTitle()));

                // Update TextField + Button nebeneinander
                TextField updateField = new TextField();
                updateField.setPlaceholder("Update hinzufügen");
                Button addUpdate = new Button("Hinzufügen");

                addUpdate.addClickListener(e -> {
                    if (!updateField.isEmpty()) {
                        service.attachedUpdate(t.getId(), new Update(updateField.getValue()));
                        Notification.show("Update hinzugefügt!");
                        UI.getCurrent().getPage().reload();
                    } else {
                        Notification.show("Bitte Text eingeben!");
                    }
                });

                HorizontalLayout inputLayout = new HorizontalLayout(updateField, addUpdate);

                // Updates unter Feld
                VerticalLayout updatesLayout = new VerticalLayout();
                updatesLayout.setPadding(false);
                updatesLayout.setSpacing(false);
                for (Update u : t.getUpdates()) {
                    updatesLayout.add(new Paragraph("• " + u.getText()));
                }

                taskCard.add(inputLayout);
                taskCard.add(updatesLayout);

                // Card Style
                taskCard.getStyle().set("border", "1px solid gray");
                taskCard.getStyle().set("padding", "10px");
                taskCard.getStyle().set("margin", "5px");
                taskCard.getStyle().set("width", "400px");

                vl.add(taskCard);
            }
            add(vl);
        } else {
            Notification.show("Keine Tasks gefunden!");
        }
    }
}
