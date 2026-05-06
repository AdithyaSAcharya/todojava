package com.example.todo.service;

import com.example.todo.model.Todo;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TodoService {

    private static final String DB_FILE = "db.txt";
    private final ObjectMapper objectMapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    private final List<Todo> todos = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @PostConstruct
    public void init() {
        loadFromFile();
    }

    public List<Todo> getAllTodos() {
        return new ArrayList<>(todos);
    }

    public Todo getTodoById(Long id) {
        return todos.stream()
                .filter(t -> id.equals(t.getId()))
                .findFirst()
                .orElse(null);
    }

    public Todo createTodo(Todo todo) {
        todo.setId(idGenerator.getAndIncrement());
        String now = Instant.now().toString();
        todo.setCreatedAt(now);
        todo.setUpdatedAt(now);
        if (todo.getStatus() == null || todo.getStatus().isEmpty()) {
            todo.setStatus("pending");
        }
        todos.add(todo);
        saveToFile();
        return todo;
    }

    public Todo updateTodo(Long id, Todo updated) {
        Todo existing = getTodoById(id);
        if (existing == null) {
            return null;
        }
        if (updated.getTodoName() != null) {
            existing.setTodoName(updated.getTodoName());
        }
        if (updated.getDescription() != null) {
            existing.setDescription(updated.getDescription());
        }
        if (updated.getTodoNotes() != null) {
            existing.setTodoNotes(updated.getTodoNotes());
        }
        if (updated.getStatus() != null) {
            existing.setStatus(updated.getStatus());
        }
        if (updated.getPriority() != null) {
            existing.setPriority(updated.getPriority());
        }
        existing.setUpdatedAt(Instant.now().toString());
        saveToFile();
        return existing;
    }

    public boolean deleteTodo(Long id) {
        boolean removed = todos.removeIf(t -> id.equals(t.getId()));
        if (removed) {
            saveToFile();
        }
        return removed;
    }

    private void loadFromFile() {
        File file = new File(DB_FILE);
        if (!file.exists()) {
            return;
        }
        try {
            List<Todo> loaded = objectMapper.readValue(file, new TypeReference<List<Todo>>() {});
            todos.clear();
            todos.addAll(loaded);
            long maxId = loaded.stream().mapToLong(Todo::getId).max().orElse(0);
            idGenerator.set(maxId + 1);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load todos from db.txt", e);
        }
    }

    private void saveToFile() {
        try {
            objectMapper.writeValue(new File(DB_FILE), todos);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save todos to db.txt", e);
        }
    }
}
