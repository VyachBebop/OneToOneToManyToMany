package com.example.onetoonetomanytomany.entity.OneToOne;


import jakarta.persistence.*;

@Entity
public class Passport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number;

    @OneToOne(mappedBy = "passport")

    private Person person;
}
