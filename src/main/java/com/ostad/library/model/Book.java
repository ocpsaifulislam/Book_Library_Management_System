package com.ostad.library.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate entrydate;
    private String title;
    private String author;
    private String publication;
    private Integer publicationYear;
    private Integer availableCopies;

    @Enumerated(EnumType.STRING)
    private Genre genre;


}
