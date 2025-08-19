package com.alura.literalura.domain;

public enum Language {
    EN, ES, FR, PT, OTHER;

    public static Language fromCode(String code) {
        return switch (code.toUpperCase()) {
            case "EN" -> EN;
            case "ES" -> ES;
            case "FR" -> FR;
            case "PT" -> PT;
            default -> OTHER;
        };
    }
}
