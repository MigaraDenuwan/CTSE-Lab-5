package com.lab.item_service.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {
    private List<String> items = new ArrayList<>(List.of("Book", "Laptop", "Phone"));

    @GetMapping
    public List<String> getItems() {
        return items;
    }

    @PostMapping
    public String addItem(@RequestBody String name) {
        items.add(name);
        return "Item added: " + name;
    }

    @GetMapping("/{id}")
    public String getItem(@PathVariable int id) {
        return items.get(id);
    }
}
