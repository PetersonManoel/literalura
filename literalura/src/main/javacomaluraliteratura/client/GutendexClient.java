package com.alura.literalura.client;

import com.alura.literalura.domain.Author;
import com.alura.literalura.domain.Book;
import com.alura.literalura.domain.Language;
import com.alura.literalura.dto.GutendexAuthorDTO;
import com.alura.literalura.dto.GutendexBookDTO;
import com.alura.literalura.dto.GutendexResponseDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class GutendexClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE_URL = "https://gutendex.com/books/?search=";

    public Optional<Book> fetchBookByTitle(String title) {
        try {
            String url = BASE_URL + title.replace(" ", "+");
            GutendexResponseDTO response = restTemplate.getForObject(url, GutendexResponseDTO.class);
            if (response == null || response.getResults() == null || response.getResults().isEmpty()) {
                return Optional.empty();
            }

            GutendexBookDTO dto = response.getResults().get(0);
            Book book = mapDtoToBook(dto);
            return Optional.of(book);

        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    private Book mapDtoToBook(GutendexBookDTO dto) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setDownloadCount(dto.getDownloadCount());
        book.setLanguage(Language.fromCode(dto.getLanguage()));

        Set<Author> authors = dto.getAuthors().stream()
                .map(this::mapDtoToAuthor)
                .collect(Collectors.toSet());

        book.setAuthors(authors);
        authors.forEach(a -> a.getBooks().add(book));

        return book;
    }

    private Author mapDtoToAuthor(GutendexAuthorDTO dto) {
        Author author = new Author();
        author.setName(dto.getName());
        author.setBirthYear(dto.getBirthYear());
        author.setDeathYear(dto.getDeathYear());
        return author;
    }
}
