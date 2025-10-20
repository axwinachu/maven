package com.sample_1.Hello;

import org.springframework.stereotype.Component;

@Component
public class Todorepository {
    String getAllTodos(){
        return  "todos";
    }
}
