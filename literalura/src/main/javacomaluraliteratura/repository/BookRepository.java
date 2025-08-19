package com.alura.literalura.repository;

import com.alura.literalura.domain.Book;
import com.alura.literalura.domain.Language;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByLanguage(Language language);
}
