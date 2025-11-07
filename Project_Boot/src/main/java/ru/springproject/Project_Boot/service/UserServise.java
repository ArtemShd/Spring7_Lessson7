package ru.springproject.Project_Boot.service;

import ru.springproject.Project_Boot.model.User;

import java.util.List;

public interface UserServise {
    List<User> getAllUsers();
    void saveUser(User user);
    void updateUser(User user);
    void deleteUser(int id);
    User getUserById(int id);
}
