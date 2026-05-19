package com.library.domain;

public record Book(String id, String title, String author) {
    public String displayFormat(boolean isCheckedOut) {
        String status = isCheckedOut ? "[Checked Out]" : "[Available]";
        return String.format("ID: %s | %s by %s %s", id, title, author, status);
    }
}
