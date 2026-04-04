package com.davi.dev.projeto.spring.controller;

import com.davi.dev.projeto.spring.domain.User;
import com.davi.dev.projeto.spring.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("hello-world")
public class HelloWorldController {

    //tem essa forma
    @Autowired
    private HelloWorldService helloWorldService;

    // e estar
    //public  HelloWorldController(HelloWorldService helloWorldService ){
      //  this.helloWorldService = helloWorldService;
    //}

    // GET /hello-world

    @GetMapping
    public String helloWorld(){
        return helloWorldService.helloWorld("Davi");
    }

    @PostMapping
    public String helloWorldPost(@RequestBody User body){
        return "Hello World" + body.getName();
    }

    @PostMapping("/{id}")
    public String helloWorldPost(@PathVariable("id") String id,@RequestParam(value = "filter", defaultValue = "nenhum") String filter, @RequestBody User body){
        return "Hello World" + body.getName() + id + filter;
    }


}
