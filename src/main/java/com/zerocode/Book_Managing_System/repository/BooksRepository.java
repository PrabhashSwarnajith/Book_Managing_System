package com.zerocode.Book_Managing_System.repository;

import com.zerocode.Book_Managing_System.dto.response.BookResponse;
import com.zerocode.Book_Managing_System.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BooksRepository extends JpaRepository<Book,Long> {

    @Query("SELECT new com.zerocode.Book_Managing_System.dto.response.BookResponse(b.bookName, b.bookPrice, b.bookAuthor, 'Fetched successfully') FROM Book b")
    List<BookResponse> findAllProjectedBy();
}
