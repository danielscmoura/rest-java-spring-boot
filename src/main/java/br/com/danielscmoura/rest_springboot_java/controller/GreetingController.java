package br.com.danielscmoura.rest_springboot_java.controller;

import br.com.danielscmoura.rest_springboot_java.model.Greeting;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

@RestController
public class GreetingController {

    private static final String template = "Hello, %s";
    private final AtomicLong counter = new AtomicLong();

    // http://localhost:8080/greeting?name=Daniel
    @RequestMapping("/greeting")
    public Greeting greeting(
            @RequestParam(value = "name", defaultValue = "BigCreator" )
            String name){
        return new Greeting(counter.incrementAndGet(), String.format(template, name));
    }
}
