package com.example.library.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class BookController {

    @GetMapping("/books/public")
    public List<Map<String, String>> publicBooks() {
        return List.of(
            Map.of("id", "1", "title", "Public Book 1"),
            Map.of("id", "2", "title", "Public Book 2")
        );
    }

    @GetMapping("/books")
    public List<Map<String, String>> books() {
        return List.of(
            Map.of("id", "1", "title", "Spring in Action", "author", "Craig Walls"),
            Map.of("id", "2", "title", "Effective Java", "author", "Joshua Bloch")
        );
    }
}
