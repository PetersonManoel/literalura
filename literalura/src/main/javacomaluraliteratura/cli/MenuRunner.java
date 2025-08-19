package com.alura.literalura.cli;

import com.alura.literalura.domain.*;
import com.alura.literalura.service.CatalogService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class MenuRunner implements CommandLineRunner {
    private final CatalogService service;

    public MenuRunner(CatalogService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            printMenu();
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1" -> buscarLivro(sc);
                case "2" -> listarLivros();
                case "3" -> listarAutores();
                case "4" -> listarAutoresPorAno(sc);
                case "5" -> listarLivrosPorIdioma(sc);
                case "0" -> { System.out.println("Até a próxima!"); return; }
                default -> System.out.println("Opção inválida. Tente novamente.\n");
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("\n===== LiterAlura =====");
        System.out.println("1) Buscar livro pelo título (API + salvar)");
        System.out.println("2) Listar livros registrados");
        System.out.println("3) Listar autores");
        System.out.println("4) Listar autores vivos em determinado ano");
        System.out.println("5) Listar livros por idioma [ES, EN, FR, PT]");
        System.out.println("0) Sair");
        System.out.print("Escolha: ");
    }

    private void buscarLivro(Scanner sc) {
        System.out.print("Digite o título do livro: ");
        String title = sc.nextLine().trim();
        service.fetchAndSaveBookByTitle(title).ifPresentOrElse(book -> {
            System.out.printf("Salvo: %s | %s | downloads=%d%n", book.getTitle(), book.getLanguage(), book.getDownloadCount());
            book.getAuthors().forEach(a -> System.out.println("  Autor: " + a));
        }, () -> System.out.println("Nenhum resultado encontrado para o título informado."));
    }

    private void listarLivros() {
        List<Book> books = service.listAllBooks();
        if (books.isEmpty()) { System.out.println("Nenhum livro cadastrado."); return; }
        books.forEach(b -> {
            System.out.printf("- %s | %s | downloads=%d%n", b.getTitle(), b.getLanguage(), b.getDownloadCount());
            b.getAuthors().forEach(a -> System.out.println("  Autor: " + a));
        });
    }

    private void listarAutores() {
        List<Author> authors = service.listAllAuthors();
        if (authors.isEmpty()) { System.out.println("Nenhum autor cadastrado."); return; }
        authors.forEach(a -> {
            System.out.println("- " + a);
            a.getBooks().forEach(b -> System.out.println("  Livro: " + b.getTitle()));
        });
    }

    private void listarAutoresPorAno(Scanner sc) {
        System.out.print("Ano (ex.: 1800): ");
        String s = sc.nextLine().trim();
        try {
            int year = Integer.parseInt(s);
            List<Author> alive = service.listAuthorsAliveIn(year);
            if (alive.isEmpty()) { System.out.println("Nenhum autor vivo no ano informado."); return; }
            alive.forEach(a -> System.out.println("- " + a));
        } catch (NumberFormatException e) {
            System.out.println("Ano inválido.");
        }
    }

    private void listarLivrosPorIdioma(Scanner sc) {
        System.out.print("Idioma [ES, EN, FR, PT]: ");
        String code = sc.nextLine().trim().toUpperCase();
        Language lang = switch (code) {
            case "EN" -> Language.EN;
            case "ES" -> Language.ES;
            case "FR" -> Language.FR;
            case "PT" -> Language.PT;
            default -> Language.OTHER;
        };
        if (lang == Language.OTHER) { System.out.println("Idioma não suportado."); return; }
        List<Book> books = service.listBooksByLanguage(lang);
        if (books.isEmpty()) { System.out.println("Não há livros nesse idioma no banco."); return; }
        books.forEach(b -> System.out.printf("- %s | %s | downloads=%d%n", b.getTitle(), b.getLanguage(), b.getDownloadCount()));
    }
}
