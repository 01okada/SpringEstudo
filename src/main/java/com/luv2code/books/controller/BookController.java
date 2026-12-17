package com.luv2code.books.controller;

import com.luv2code.books.Dto.BookRequest;
import com.luv2code.books.entity.Book;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/api/books")
public class BookController {

    private final List<Book> books = new ArrayList<>();

    public BookController(){
        initializeBooks();
    }

    private void initializeBooks() {
        books.addAll(List.of(
                new Book(1,"Computer Science Pro","Chad Darby", "Computer Science", 5 ),
                new Book(2,"Java Spring Master","Eric Roby", "Computer Science", 5 ),
                new Book(3,"Why 1+1 Rocks","Adil A.", "Math", 5 ),
                new Book(4,"How Bears Hibernate","Bob b.", "Science", 2),
                new Book(5,"A pirate's Treasure","Curc C.", "History", 2 ),
                new Book(6,"Why 2+3 is better","Adil A", "math", 1 )
        ));
    }


    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Book> getBooks(@RequestParam(required = false) String category) {
        if (category == null) {
            return books;
        }
        return books.stream()
                .filter(book -> book.getCategory().equalsIgnoreCase(category))
                .toList();

    }


    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Book getBookById(@PathVariable @Min(value = 1) long id){
       return books.stream()
               .filter(book -> book.getId() == (id))
               .findFirst()
               .orElse(null);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createBook( @Valid @RequestBody BookRequest bookRequest) {
       long id = books.isEmpty() ? 1 : books.get(books.size() - 1).getId() + 1;
        Book book = convertToBook(id, bookRequest);

        books.add(book);

    }

    @PutMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateBook( @Valid @PathVariable @Min(value = 1) long id, @RequestBody BookRequest bookRequest){
        for (int i = 0; i < books.size(); i++ ){
            if(books.get(i).getId() == id){
                Book updatedBook = convertToBook(id, bookRequest);
                books.set(i, updatedBook);
                return;
            }
        }
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(@PathVariable @Min(value = 1) long id){
        books.removeIf(book -> book.getId() == id);
    }

    private Book convertToBook(long id, BookRequest bookRequest){
            return new Book(
                    id,
                    bookRequest.getTitle(),
                    bookRequest.getAuthor(),
                    bookRequest.getCategory(),
                    bookRequest.getRating()
            );
        }
    }



