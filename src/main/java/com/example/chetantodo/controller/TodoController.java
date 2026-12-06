package com.example.chetantodo.controller;


import com.example.chetantodo.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class TodoController {

    private final TodoRepository todoRepository;

    @GetMapping({"", "/","/home","/chtn"})
    public String showHomePage(){

        todoRepository.findAll();
        return "index";
    }

}
