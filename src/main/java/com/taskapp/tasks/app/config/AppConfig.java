/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taskapp.tasks.app.config;

import com.taskapp.tasks.app.service.TaskService;
import com.taskapp.tasks.app.service.impl.TaskServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 *
 * @author ThinkPad
 */
@Configuration
@ComponentScan({"com.taskapp.tasks.app"})
public class AppConfig {

    @Bean
    public TaskService taskService() {
        return new TaskServiceImpl();
    }

}
