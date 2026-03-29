package com.example.soccermanagementapp.repository;

import com.example.soccermanagementapp.model.SoccerEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Repository<T extends SoccerEntity> {
    private List<T> items;

    public Repository() {
        items = new ArrayList<>();
    }

    public void addItem(T item) {
        items.add(item);
    }

    public List<T> getAllItems() {
        return new ArrayList<>(items);
    }

    public List<T> filterItems(Predicate<T> condition) {
        return items.stream()
                .filter(condition)
                .collect(Collectors.toList());
    }
}