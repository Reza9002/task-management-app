package com.example.demo.service;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)  // bei sTest gibt es Abhängigkeit . Hier muss erst Test 1 und dann test2
                                                       // ausgeführt werden deshalb müssen wir diese Annotation benutzen und otder bei Test
                                                       //fest legen Hier @oder(1)  für methode create()
class PostServiceTest {

    @Autowired
    PostService service;

    @Test
    @Order(1)
    void create() {
        Post p1=new Post("Erster Post");
        Post p2=new Post("Zweiter Post");
        Post p3=new Post("Dritter Post");
        service.create(p1,p2,p3);
    }

    @Test
    @Order(2)
    void attachedComment() {
        service.attachedComment(1,new Comment("Hallo"));
        service.attachedComment(2,new Comment("Guten Tag"));
        service.attachedComment(3,new Comment("Tschüss"));
    }
}