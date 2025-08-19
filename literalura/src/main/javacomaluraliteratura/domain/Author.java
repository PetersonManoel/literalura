package com.alura.literalura.domain;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer birthYear;
    private Integer deathYear;

    @ManyToMany(mappedBy = "authors")
    private Set<Book> books = new HashSet<>();

    // getters e setters
    @Override
    public String toString() {
        return name + " (" + birthYear + " - " + (deathYear != null ? deathYear : "") + ")";
    }
}
