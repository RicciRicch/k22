/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.taskapp.tasks.app.service;

import com.taskapp.tasks.app.model.Task;
import java.util.List;

/**
 *
 * @author ThinkPad
 */
public interface TaskService {
    List<Task> getTasks(String username);
    Task getTask(String username, Long id);
    void addTask(String username, String naziv, String opis);
    void updateTask(String username, Long id, String naziv, String opis);
    void deleteTask(String username, Long id);
    void toggleStatus(String username, Long id);
    
}
