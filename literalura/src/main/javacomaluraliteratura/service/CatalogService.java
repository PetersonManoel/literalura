package com.alura.literalura.service;

import com.alura.literalura.client.GutendexClient;
import com.alura.literalura.domain.Author;
import com.alura.literalura.domain.Book;
import com.alura.literalura.domain.Language;
import com.alura.literalura.repository.AuthorRepository;
import com.alura.literalura.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class CatalogService {

    private final GutendexClient client;
    private final BookRepository bookRepo;
    private final AuthorRepository authorRepo;

    public CatalogService(GutendexClient client, BookRepository bookRepo, AuthorRepository authorRepo) {
        this.client = client;
        this.bookRepo = bookRepo;
        this.authorRepo = authorRepo;
    }

    @Transactional
    public Optional<Book> fetchAndSaveBookByTitle(String title) {
        return client.fetchBookByTitle(title)
                .map(bookRepo::save);
    }

    public List<Book> listAllBooks() { return bookRepo.findAll(); }
    public List<Author> listAllAuthors() { return authorRepo.findAll(); }
    public List<Author> listAuthorsAliveIn(int year) {
        return authorRepo.findAll().stream()
                .filter(a -> (a.getBirthYear() != null && a.getBirthYear() <= year) &&
                             (a.getDeathYear() == null || a.getDeathYear() >= year))
                .toList();
    }
    public List<Book> listBooksByLanguage(Language lang) { return bookRepo.findByLanguage(lang); }
}
