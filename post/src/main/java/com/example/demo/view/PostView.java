package com.example.demo.view;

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

@Route("post")
public class PostView extends VerticalLayout {

    private final PostService service;
    private VerticalLayout vl = new VerticalLayout();

    public PostView(PostService service) {
        this.service = service;

        // Button zur Startseite
        Button homeButton = new Button("Zur Startseite");
        homeButton.addClickListener(e -> UI.getCurrent().navigate("/"));
        add(homeButton);

        H2 postTitle = new H2("Alle Posts");
        add(postTitle);

        List<Post> posts = service.getAllPosts();

        if (posts != null && !posts.isEmpty()) {
            for (Post p : posts) {

                VerticalLayout postCard = new VerticalLayout();
                postCard.add(new H2(p.getTitle()));

                // Kommentar TextField + Button nebeneinander
                TextField commentField = new TextField();
                commentField.setPlaceholder("Kommentar hinzufügen");
                Button addComment = new Button("Hinzufügen");

                addComment.addClickListener(e -> {
                    if (!commentField.isEmpty()) {
                        service.attachedComment(p.getId(), new Comment(commentField.getValue()));
                        Notification.show("Kommentar hinzugefügt!");
                        UI.getCurrent().getPage().reload(); // neu laden, Kommentare sichtbar
                    } else {
                        Notification.show("Bitte Text eingeben!");
                    }
                });

                HorizontalLayout inputLayout = new HorizontalLayout(commentField, addComment);

                // Kommentare unter Feld + Button
                VerticalLayout commentsLayout = new VerticalLayout();
                commentsLayout.setPadding(false);
                commentsLayout.setSpacing(false);
                for (Comment c : p.getComments()) {
                    commentsLayout.add(new Paragraph("• " + c.getText()));
                }

                postCard.add(inputLayout);       // Feld + Button
                postCard.add(commentsLayout);    // Kommentare darunter

                // Card Style
                postCard.getStyle().set("border", "1px solid gray");
                postCard.getStyle().set("padding", "10px");
                postCard.getStyle().set("margin", "5px");
                postCard.getStyle().set("width", "400px");

                vl.add(postCard);
            }
            add(vl);
        } else {
            Notification.show("Keine Posts gefunden!");
        }
    }
}
