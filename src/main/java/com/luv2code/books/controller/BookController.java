package com.luv2code.books.controller;

import com.luv2code.books.Dto.BookRequest;
import com.luv2code.books.Exception.BookErrorResponse;
import com.luv2code.books.Exception.BookNotFoundException;
import com.luv2code.books.entity.Book;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Tag(name = "Books Rest Api Books", description = "Operations related to books")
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

    @Operation(summary = "Get all books", description = "Retrieve a list of all available books")
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Book> getBooks(@Parameter(description = "Optional query parameter") @RequestParam(required = false) String category) {
        if (category == null) {
            return books;
        }
        return books.stream()
                .filter(book -> book.getCategory().equalsIgnoreCase(category))
                .toList();

    }

    @Operation(summary = "Get a book by id ", description = "Retrieve a especific book by id")
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Book getBookById(@Parameter(description = "Id of a book to the retrieve")@PathVariable @Min(value = 1) long id){
       return books.stream()
               .filter(book -> book.getId() == (id))
               .findFirst()
               .orElseThrow(
                       () -> new BookNotFoundException("Book not found " + id)
               );
    }

    @Operation(summary = "Create a new book", description = "Add a new book to the list")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createBook(@Valid @RequestBody BookRequest bookRequest) {
       long id = books.isEmpty() ? 1 : books.get(books.size() - 1).getId() + 1;
        Book book = convertToBook(id, bookRequest);

        books.add(book);

    }
    @Operation(summary = "Updated book", description = "Update details of an existing books")
    @PutMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Book updateBook(@Parameter(description = "Id of the book to update")  @Valid @PathVariable @Min(value = 1) long id, @RequestBody BookRequest bookRequest){
        for (int i = 0; i < books.size(); i++ ){
            if(books.get(i).getId() == id){
                Book updatedBook = convertToBook(id, bookRequest);
                books.set(i, updatedBook);
                return updatedBook;
            }
        }
        throw new BookNotFoundException("Book not found " + id);
    }
    @Operation(summary = "Delete a book", description = "Remove a book from the list")
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(@Parameter(description = "Id of the book to delete")@PathVariable @Min(value = 1) long id){

        books.stream()
                .filter(book -> book.getId() == (id))
                .findFirst()
                .orElseThrow(
                        () -> new BookNotFoundException("Book not found " + id)
                );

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

        @ExceptionHandler
        public ResponseEntity<BookErrorResponse> handleException(BookNotFoundException exc){
            BookErrorResponse bookErrorResponse = new BookErrorResponse(
                    HttpStatus.NOT_FOUND.value(),
                    exc.getMessage(),
                    System.currentTimeMillis()
            );
            return new ResponseEntity<>(bookErrorResponse, HttpStatus.NOT_FOUND);
        }

    }



