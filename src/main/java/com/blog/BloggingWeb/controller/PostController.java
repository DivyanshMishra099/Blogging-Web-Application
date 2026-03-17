package com.blog.BloggingWeb.controller;

import com.blog.BloggingWeb.model.Post;
import com.blog.BloggingWeb.repository.PostRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Controller
public class PostController {
    @Autowired
    PostRepo repo;
    @GetMapping("/")
    public String getHomePage(Model model){
        model.addAttribute("listPosts",repo.findAll());
        return "index";
    }
    @PostMapping("/save")
    public String savePost(@ModelAttribute("post") Post post){
        repo.save(post);
        return "redirect:/";
    }
    @GetMapping("/new")
    public String addNewPost(Model model){
        model.addAttribute("post",new Post());
        return "newPost";
    }
    @GetMapping("/edit/{id}")
    public String editPost(@PathVariable int id, Model model){
        model.addAttribute("post",repo.findById(id));
        return "editPost";
    }
    @PostMapping("/update")
    public String updatePost(@ModelAttribute("post") Post post){
        repo.save(post);
        return "redirect:/";
    }
    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable int id){
        repo.deleteById(id);
        return "redirect:/";
    }
}
