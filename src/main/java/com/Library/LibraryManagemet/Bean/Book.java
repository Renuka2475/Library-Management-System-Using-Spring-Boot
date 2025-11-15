package com.Library.LibraryManagemet.Bean;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "BOOK")
public class Book {
    @Id
    private long id;
    private String title;
    private String author;
    @Temporal(TemporalType.DATE)
    private Date publishDate;

    public Book() {
    }

    public Book(String title, String author) {
        this.title = title;
        this.author = author;

    }

    public Book(long id, String title, String author, Date publishDate) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publishDate = publishDate;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Date getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(Date publishDate) {
        this.publishDate = publishDate;
    }
}
