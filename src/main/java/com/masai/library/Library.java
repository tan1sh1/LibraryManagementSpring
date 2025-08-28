package com.masai.library;

import java.util.List;

public class Library {
    private String name;
    private Member member;
    private List<Book> books;

    public void setName(String name) {
        this.name = name;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    @Override
    public String toString() {
        return "Library{" +
                "name='" + name + '\'' +
                ", member=" + member +
                ", books=" + books +
                '}';
    }
}
