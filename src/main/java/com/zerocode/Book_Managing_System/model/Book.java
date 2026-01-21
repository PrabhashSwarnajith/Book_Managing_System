package com.zerocode.Book_Managing_System.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookId;
    private String bookName;
    private Integer bookPrice;
    private String bookAuthor;

    @OneToMany(mappedBy = "author")
    private List<Author> authorList;
}
