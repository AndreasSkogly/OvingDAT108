package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

public class User {
    @Id
    private Long id;
    private String name;
}
