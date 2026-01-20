package com.zerocode.Book_Managing_System.service.impl;


import com.zerocode.Book_Managing_System.model.Author;
import com.zerocode.Book_Managing_System.repository.AuthorRepository;
import com.zerocode.Book_Managing_System.service.AuthorService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@AllArgsConstructor
@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Author> returnAuthors() {
         return authorRepository.findAll();
    }

    @Override
    @Transactional
    public Author addAuthors(Author author) {
        return authorRepository.save(author);
    }

    @Override
    @Transactional
    public void removeAuthor(Long authorId) {
        authorRepository.deleteById(authorId);
    }
}
