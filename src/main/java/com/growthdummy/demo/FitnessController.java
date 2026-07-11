package com.growthdummy.demo;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fitnesss")
public class FitnessController {

    private final FitnessService service;

    public FitnessController(FitnessService service) {
        this.service = service;
    }

    @GetMapping
    public List<Fitness> list() {
        return service.findAll();
    }

    @PostMapping
    public Fitness create(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        // potential NullPointerException if "name" is absent (smell)
        return service.create(name.trim());
    }
}
