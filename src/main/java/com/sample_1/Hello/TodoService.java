package com.sample_1.Hello;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

//Bean
@Service
public class TodoService {
    //AutoWire
    @Autowired
    private Todorepository todorepository;
    public void getTodos(){
        System.out.println(todorepository.getAllTodos());
    }
}
