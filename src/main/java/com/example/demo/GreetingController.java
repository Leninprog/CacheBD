package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*") //Esta linea y el nuevo import son encargados de permitir las peticiones desde cualquier origen, ideal para desarrollo.
public class GreetingController {

    @Autowired
    private GreetingService greetingService;

    @GetMapping("/greeting")
    public Greeting greeting(@RequestParam(defaultValue = "World") String name) {
        GreetingEntity ge = greetingService.getGreetingByName(name);
        return new Greeting(ge.getId(), ge.getContent());
    }
}
