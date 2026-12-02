package com.rabtech.business.domain;
public abstract class Person {
    private final String id;
    private String name;
    protected Person(String id, String name) { this.id = id; setName(name); }
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty");
        this.name = name;
    }
    public abstract String getRole();
}
