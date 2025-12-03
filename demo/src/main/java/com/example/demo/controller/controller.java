package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.post;
import com.example.demo.repository.Postrepo;

@Controller
public class controller {
    @Autowired
    Postrepo repo;

   @GetMapping("/")
   public String viewhomepage(Model model){
    model.addAttribute("post",repo.findAll());
    return "index";
   }
   @GetMapping("/new")
   public String newpost(Model model){
    model.addAttribute("post", new post());
    return "newpost";
   }
    @PostMapping("/save")
    public String savepost(@ModelAttribute("post") post p){
        repo.save(p);
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String editpostbyid(@PathVariable int id, Model model){
        post p = repo.findById(id).get();
        model.addAttribute("post", p);
        return "edit_post";

    }
    @PostMapping("/update")
    public String editedpost(@ModelAttribute("post") post p){
        repo.save(p);
        return "redirect:/";
   
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        repo.deleteById(id);
        return "redirect:/";
    }
    

}
  

    



    
    


    

