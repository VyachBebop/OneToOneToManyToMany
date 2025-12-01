package com.example.onetoonetomanytomany.entity.OneToOne;


import jakarta.persistence.*;

@Entity
public class Person {

   @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String fullName;

    @OneToOne()
    @JoinColumn(
            name = "passport_id",
            referencedColumnName = "id",
            unique = true
    )

    private Passport passport;
}