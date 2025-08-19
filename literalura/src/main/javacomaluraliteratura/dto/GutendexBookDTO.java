package com.alura.literalura.dto;
import java.util.List;

public class GutendexBookDTO {
    private String title;
    private int download_count;
    private List<GutendexAuthorDTO> authors;
    private List<String> languages;

    public String getTitle() { return title; }
    public int getDownloadCount() { return download_count; }
    public List<GutendexAuthorDTO> getAuthors() { return authors; }
    public String getLanguage() { return languages.get(0); }
}
