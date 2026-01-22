package com.zerocode.Book_Managing_System.service.impl;

import com.zerocode.Book_Managing_System.dto.request.BookRequest;
import com.zerocode.Book_Managing_System.dto.response.BookResponse;
import com.zerocode.Book_Managing_System.model.Book;
import com.zerocode.Book_Managing_System.repository.BooksRepository;
import com.zerocode.Book_Managing_System.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Service
public class BookServiceImpl implements BookService {

    private BooksRepository booksRepository;


    @Transactional(readOnly = true)
    @Override
    public List<BookResponse> returnAllBooks() {
        System.out.println(" Get All Book ");
        return booksRepository.findAllProjectedBy();
    }

    @Override
    public BookResponse addBook(BookRequest bookRequest) {
        Book book = new Book();

        book.setBookName(bookRequest.getBookName());
        book.setBookPrice(bookRequest.getBookPrice());
        book.setBookAuthor(bookRequest.getBookAuthor());

        System.out.println(" Add Book ");

        Book savedBook = booksRepository.save(book);
        return new BookResponse(savedBook.getBookName(), savedBook.getBookPrice(), savedBook.getBookAuthor(), "Book added successfully");
    }

    @Override
    public BookResponse removeBook(Long bookId) {
        System.out.println(" Delete book " + bookId);
        booksRepository.deleteById(bookId);
        return new BookResponse(null, null, null, "Book deleted successfully");
    }


    @Override
    public BookResponse updateBook(BookRequest bookRequest, Long bookId) {

        return booksRepository.findById(bookId)
                .map(book1 -> {
                    book1.setBookName(bookRequest.getBookName());
                    book1.setBookPrice(bookRequest.getBookPrice());
                    book1.setBookAuthor(bookRequest.getBookAuthor());
                    System.out.println(" Update Book "+ bookId);
                    Book updatedBook = booksRepository.save(book1);
                    return new BookResponse(updatedBook.getBookName(), updatedBook.getBookPrice(), updatedBook.getBookAuthor(), "Update Book " + bookId);
                }).orElse(new BookResponse(null, null, null, "Book not found"));
    }
}




