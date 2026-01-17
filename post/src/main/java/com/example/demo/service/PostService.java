package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

@Service  // automatisch mit  @Autowired erzeugt
public class PostService {

    @Autowired  // erzeugt Objekt
    private PostDAO postDAO;


    public void create(Post...posts){
        Arrays.stream(posts).forEach(post -> {
            postDAO.save(post);
                }  );
    }


    public Post attachedComment(int postId , Comment comment){

        Post post = postDAO.findById(postId).orElse(null);
        if(post== null){
            throw new NoSuchElementException("id not found"+postId);
        }
        post.getComments().add(comment);

        return postDAO.save(post);
    }



    // Alle Posts abholen
    public List<Post> getAllPosts() {
        return postDAO.findAll();
    }


}
