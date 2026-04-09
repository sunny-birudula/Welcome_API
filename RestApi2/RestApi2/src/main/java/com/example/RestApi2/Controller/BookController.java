package com.example.RestApi2.Controller;

import com.example.RestApi2.Entity.Book;
import com.example.RestApi2.Repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class BookController {
    @Autowired
    private BookRepo bookRepo;

    @PostMapping("/inserting")
    public String saveBook(@RequestBody Book book) {
        Book save = bookRepo.save(book);
        if(save!=null){
            return"succcssfully inserted";
        }
        else{
            return "insertion failed";
        }
    }
    @GetMapping("/getting/{id}")
    public ResponseEntity<Book> getBook(@PathVariable Integer id){
        Optional<Book> byId = bookRepo.findById(id);
        if(byId.isPresent()){
            return new ResponseEntity<>(byId.get(),HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("deleting/{id}")
    public String deleteBook(@PathVariable Integer id){
        bookRepo.deleteById(id);
        return "";
    }
}
