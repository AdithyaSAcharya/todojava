package com.example.todo.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Todo {

    private Long id;

    @JsonProperty("todo_name")
    private String todoName;

    private String description;

    @JsonProperty("todo_notes")
    private String todoNotes;

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("priority")
    private String priority;

    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTodoName() {
        return todoName;
    }

    public void setTodoName(String todoName) {
        this.todoName = todoName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTodoNotes() {
        return todoNotes;
    }

    public void setTodoNotes(String todoNotes) {
        this.todoNotes = todoNotes;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority(){
        return priority;
    }
    
    public void setPriority(String priority){
        this.priority = priority;
    }

    
}
