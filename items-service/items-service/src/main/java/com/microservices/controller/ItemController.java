package com.microservices.itemservice.controller;

import com.microservices.itemservice.model.Item;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/items")
public class ItemController {

    private final List<Item> items = new ArrayList<>();
    private final AtomicLong idGen = new AtomicLong(1);

    public ItemController() {
        items.add(new Item(idGen.getAndIncrement(), "Laptop"));
        items.add(new Item(idGen.getAndIncrement(), "Mouse"));
    }

    @GetMapping
    public List<Item> getAll() {
        return items;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Item> getById(@PathVariable Long id) {
        return items.stream()
                .filter(i -> Objects.equals(i.getId(), id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Bonus
    @PostMapping
    public Item create(@RequestBody Item item) {
        item.setId(idGen.getAndIncrement());
        items.add(item);
        return item;
    }
}