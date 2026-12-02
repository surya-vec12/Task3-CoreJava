package com.rabtech.business.domain;
public record Department(String id, String name) {
    public Department {
        if (id == null || id.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("Department id and name are required");
    }
}
