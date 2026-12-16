package com.luv2code.books.Dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class BookRequest {

    @Size(min = 1, max = 40, message = "Title is between 1 and 40 characteres")
    private String title;

    @Size(min = 1, max = 40, message = "Author is between 1 and 40 characteres")
    private String author;

    @Size(min = 1, max = 40, message = "Category is between 1 and 40 characteres")
    private String category;

    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 5, message = "Rating canot go past 5")
    private int rating;


    public BookRequest(String author, String category, int rating, String title) {
        this.author = author;
        this.category = category;
        this.rating = rating;
        this.title = title;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}
