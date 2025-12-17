package com.rajpoot.vinay.springbootdemojpa.controller;

import com.rajpoot.vinay.springbootdemojpa.model.User;
import com.rajpoot.vinay.springbootdemojpa.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {
    @Autowired
    UserRepo userRepo;
    List<User> lu=new ArrayList<>();
    @PostMapping("/adduser")
    public String adduser(@RequestBody User user){
        userRepo.save(user);
        return "user saved !";

    }
    @GetMapping("/alluser")
    public List<User> alluser(){
        lu=userRepo.findAll();
        return lu;
    }
    @PostMapping("/loginuser")
    public String login(@RequestBody User user){

        User dbUser = userRepo.findByPass(user.getPass());

        if (dbUser != null) {
            return "Welcome: " + dbUser.getName();
        }

        return "Invalid user";
    }
}
