package ru.springproject.Project_Boot.controller;

import org.springframework.web.bind.annotation.PathVariable;
import ru.springproject.Project_Boot.model.User;
import ru.springproject.Project_Boot.service.UserServise;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    private final UserServise userServise;

    public UserController(UserServise userServise) {
        this.userServise = userServise;
    }

    @GetMapping("/")
    public String showUsers(Model model) {
        model.addAttribute("users", userServise.getAllUsers());
        return "users";
    }

    @GetMapping("/user/{id}")
    public String getUserById(@PathVariable int id, Model model) {
        model.addAttribute("user", userServise.getUserById(id));
        return "user";
    }

    @PostMapping("/update")
    public String updateUser(User user) {
        userServise.updateUser(user);
        return "redirect:/";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam int id) {
        userServise.deleteUser(id);
        return "redirect:/";
    }

    @PostMapping("/saveUser")
    public String saveUser(User user) {
        userServise.saveUser(user);
        return "redirect:/";
    }
}
