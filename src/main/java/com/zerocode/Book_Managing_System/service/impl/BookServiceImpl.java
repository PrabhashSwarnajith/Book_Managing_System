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
        // Optimization: Use JPA Constructor Projection to fetch only required fields
        // This is more efficient than fetching full entities and mapping them
        System.out.println(" Get All Book ");
        return booksRepository.findAllProjected();
    }

    @Override
    @Transactional
    public BookResponse addBook(BookRequest bookRequest) {
        Book book = new Book();
        book.setBookName(bookRequest.getBookName());
        book.setBookPrice(bookRequest.getBookPrice());
        book.setBookAuthor(bookRequest.getBookAuthor());

        System.out.println(" Add Book ");
        Book savedBook = booksRepository.save(book);

        return new BookResponse(
            savedBook.getBookName(),
            savedBook.getBookPrice(),
            savedBook.getBookAuthor(),
            "Book added successfully"
        );
    }

    @Override
    @Transactional
    public BookResponse removeBook(Long bookId) {
        System.out.println(" Delete book " + bookId);
        booksRepository.deleteById(bookId);
        return new BookResponse(null, null, null, "Book deleted successfully");
    }

    @Override
    @Transactional
    public BookResponse updateBook(BookRequest bookRequest, Long bookId) {
        return booksRepository.findById(bookId)
                .map(book -> {
                    book.setBookName(bookRequest.getBookName());
                    book.setBookPrice(bookRequest.getBookPrice());
                    book.setBookAuthor(bookRequest.getBookAuthor());
                    System.out.println(" Update Book " + bookId);
                    // No need to call save() explicitly as the method is @Transactional
                    // Hibernate dirty checking will handle the update
                    return new BookResponse(
                        book.getBookName(),
                        book.getBookPrice(),
                        book.getBookAuthor(),
                        "Book updated successfully"
                    );
                }).orElse(new BookResponse(null, null, null, "Book not found"));
    }
}
