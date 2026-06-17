/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taskapp.tasks.app.service.impl;

import com.taskapp.tasks.app.model.Task;
import com.taskapp.tasks.app.service.TaskService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author ThinkPad
 */
public class TaskServiceImpl implements TaskService {

    private Map<String, List<Task>> tasksByUser = new HashMap<>();
    private Long counterId = 0L;

    private List<Task> listaZaKorisnika(String username) {
        if (!tasksByUser.containsKey(username)) {
            tasksByUser.put(username, new ArrayList<>());
        }
        return tasksByUser.get(username);
    }

    @Override
    public List<Task> getTasks(String username) {
        return listaZaKorisnika(username);
    }

    @Override
    public Task getTask(String username, Long id) {
        for (Task t : listaZaKorisnika(username)) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }

    @Override
    public void addTask(String username, String naziv, String opis) {
        Task t = new Task(++counterId,naziv,opis);
        listaZaKorisnika(username).add(t);
    }

    @Override
    public void updateTask(String username, Long id, String naziv, String opis) {
        Task t = getTask(username, id);
        if(t!=null){
            t.setNaziv(naziv);
            t.setOpis(opis);
        }
    }

    @Override
    public void deleteTask(String username, Long id) {
        listaZaKorisnika(username).removeIf(t -> t.getId().equals(id));
    }

    @Override
    public void toggleStatus(String username, Long id) {
        Task t = getTask(username, id);
        if(t!=null){
            t.setZavrsen(!t.isZavrsen());
        }
    }
    

}
