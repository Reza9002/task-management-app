package com.example.demo.view;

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

    private final PostService service;
    private VerticalLayout vlayout = new VerticalLayout();

    public MainView(PostService service) {
        this.service = service;
        createUI();
        add(vlayout);
    }

    private void createUI() {
        H1 title = new H1("Post - Kommentar");

        // Textfelder für 3 Posts
        TextField post1 = new TextField("Post 1");
        TextField post2 = new TextField("Post 2");
        TextField post3 = new TextField("Post 3");

        // Button: Posts speichern
        Button saveButton = new Button("Speichern");
        saveButton.addClickListener(e -> {
            if (post1.isEmpty() && post2.isEmpty() && post3.isEmpty()) {
                Notification.show("Bitte mindestens ein Feld ausfüllen!");
                return;
            }

            if (!post1.isEmpty()) service.create(new Post(post1.getValue()));
            if (!post2.isEmpty()) service.create(new Post(post2.getValue()));
            if (!post3.isEmpty()) service.create(new Post(post3.getValue()));

            Notification.show("Posts gespeichert!");
            UI.getCurrent().navigate("post");
        });

        // Button: nur navigieren
        Button navigateButton = new Button("Zur Post-Seite");
        navigateButton.addClickListener(e -> UI.getCurrent().navigate("post"));

        // Buttons nebeneinander
        HorizontalLayout hl = new HorizontalLayout(saveButton, navigateButton);

        // Layout hinzufügen
        vlayout.add(title, post1, post2, post3, hl);

        // Styling
        vlayout.getStyle().set("padding", "20px");
        vlayout.getStyle().set("max-width", "500px");
    }
}
