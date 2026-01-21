package com.rakib.bookMngt.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Data
@NoArgsConstructor
@ToString
@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private String publication;
    private int publicationYear;
    private int availableCopies;

    public Book(String title, String author, String publication,
                int publicationYear, int availableCopies) {
        this.title = title;
        this.author = author;
        this.publication = publication;
        this.publicationYear = publicationYear;
        this.availableCopies = availableCopies;
    }
}
