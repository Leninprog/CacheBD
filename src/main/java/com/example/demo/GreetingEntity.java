package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class GreetingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String content;

    protected GreetingEntity() {

    }

    public GreetingEntity(String name, String content) {
        this.name = name;
        this.content = content;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getContent() { return content; }
    public void setName(String name) { this.name = name; }
    public void setContent(String content) { this.content = content; }
}
