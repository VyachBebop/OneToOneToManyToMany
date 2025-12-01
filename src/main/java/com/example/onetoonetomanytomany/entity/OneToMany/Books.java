package com.example.onetoonetomanytomany.entity.OneToMany;

import jakarta.persistence.*;


@Entity
public class Books {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToOne
    @JoinColumn(name = "library_id")
    private Library library;
}