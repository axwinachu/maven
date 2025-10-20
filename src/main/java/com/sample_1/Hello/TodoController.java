package com.sample_1.Hello;

import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/todos")
public class TodoController {
    @Autowired
    private  TodoService todoService;
     @GetMapping("")
    String display(){
          todoService.getTodos();
         return "asmple";
     }
     @GetMapping("/page2/{id}")
    String page2(@PathVariable long id){
         return "page"+id;
     }
     //request param
     @GetMapping("/page3")
     String page3(@RequestParam("tid") long id){
         return "page"+id;
     }
    @PostMapping("/page4")
    String page4(@RequestBody String body){
        return body;
    }
    @PutMapping("/{id}")
    String page5(@PathVariable long id){
        return "upadate"+id;
    }
    @DeleteMapping("/{id}")
    String page6(@PathVariable long id){
        return "deleted"+id;
    }
    @PatchMapping("/{id}")
    String dle(@PathVariable long id){
         return "patch:"+id;
    }
}