package com.example.Book_API.controller;

import com.example.Book_API.entity.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/book")
public class BookController {
    private Map<Long, Book> bookDb=new HashMap<>();
    @GetMapping
    public ResponseEntity<List<Book>> getAllBook(){
        return ResponseEntity.ok(new ArrayList<>(bookDb.values()));
    }
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book){
        bookDb.put(book.getId(), book);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id){
        Book book=bookDb.get(id);
        if(book==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(book);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Void> getUpdatedBook(@PathVariable Long id,@RequestBody Book book){
        Book book1=bookDb.get(id);
        if(book1==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        bookDb.put(id,book1);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/{id}/price")
    public ResponseEntity<Book> updatePrice(@PathVariable Long id,@RequestBody Double newPrice){
        Book book=bookDb.get(id);
        if(book==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        book.setPrice(newPrice);
        return ResponseEntity.ok(book);
    }
    @DeleteMapping("/{id}")

    public ResponseEntity<Book> deleteBook(@PathVariable Long id){
        Book book=bookDb.remove(id);
        if(book==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.noContent().build();
    }
}
