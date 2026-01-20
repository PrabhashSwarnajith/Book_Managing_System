package com.zerocode.Book_Managing_System.service.impl;

import com.zerocode.Book_Managing_System.dto.request.BookRequest;
import com.zerocode.Book_Managing_System.dto.response.BookResponse;
import com.zerocode.Book_Managing_System.model.Book;
import com.zerocode.Book_Managing_System.repository.BooksRepository;
import com.zerocode.Book_Managing_System.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@AllArgsConstructor
@Service
public class BookServiceImpl implements BookService {

    private final BooksRepository booksRepository;

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> returnAllBooks() {
        // Optimization: Using projected query to avoid loading full entities
        return booksRepository.findAllProjected();
    }

    @Override
    @Transactional
    public BookResponse addBook(BookRequest bookRequest) {
        Book book = new Book();
        book.setBookName(bookRequest.getBookName());
        book.setBookPrice(bookRequest.getBookPrice());
        book.setBookAuthor(bookRequest.getBookAuthor());

        Book savedBook = booksRepository.save(book);
        return mapToResponse(savedBook, "Added Successfully");
    }

    @Override
    @Transactional
    public BookResponse removeBook(Long bookId) {
        booksRepository.deleteById(bookId);
        BookResponse response = new BookResponse();
        response.setMassage("Deleted Successfully");
        return response;
    }

    @Override
    @Transactional
    public BookResponse updateBook(BookRequest bookRequest, Long bookId) {
        return booksRepository.findById(bookId)
                .map(book -> {
                    book.setBookName(bookRequest.getBookName());
                    book.setBookPrice(bookRequest.getBookPrice());
                    book.setBookAuthor(bookRequest.getBookAuthor());
                    // Changes are automatically flushed at end of @Transactional method
                    return mapToResponse(book, "Updated Successfully");
                }).orElseGet(() -> {
                    BookResponse response = new BookResponse();
                    response.setMassage("Book not found");
                    return response;
                });
    }

    private BookResponse mapToResponse(Book book, String message) {
        return new BookResponse(
                book.getBookName(),
                book.getBookPrice(),
                book.getBookAuthor(),
                message
        );
    }
}




