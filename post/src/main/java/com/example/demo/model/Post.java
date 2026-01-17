package com.example.demo.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * Model-Entity
 */

//@Table(name = "USER")
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//MySQL AutoIncrementC
    @Column (name ="id" , nullable = false)
    private Integer id;

    @OneToMany(cascade = CascadeType.ALL , fetch = FetchType.EAGER  ) // nicht Lazy warum????
    @JoinColumn(name = "post_id")  //Fremdschlüssel  von Comment
    private List<Comment> comments = new ArrayList<>();   // wichtig Hier initialisieren sonst nullpointerException haben wir

    private String title;

    public Post(String title) {
        this.title = title;
    }
}
