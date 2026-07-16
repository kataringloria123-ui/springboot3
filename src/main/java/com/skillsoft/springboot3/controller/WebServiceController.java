package com.skillsoft.springboot3.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping(value = "/organitation/")
public class WebServiceController {

//    @GetMapping("/info")
//    public String myName(@RequestParam(name="orgName", defaultValue = "Skillsoft") String name) {
//        return "<h2> Welcome to Spring Boot at <i>" + name + "</i>! This is an HTTP Get Request</h2>";
//    }

//    @GetMapping("/info/{name}")
//    public String myName(@RequestParam(name="name") String name) {
//        return "<h2> Welcome to Spring Boot at <i>" + name + "</i>! This is an HTTP Get Request</h2>";
//    }

    @GetMapping("/")
    public String formPage() {
        return "editName";
    }

    @ResponseBody
    @GetMapping("/info")
    public String myName(@RequestParam(defaultValue = "Skillsoft") String name) {
        return "<h2> Welcome to Spring Boot at <i>" + name + "</i>! This is an HTTP Get Request</h2>";
    }
}
