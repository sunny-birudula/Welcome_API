package com.example.RestApi2.Service;

import com.example.RestApi2.Entity.Book;
import com.example.RestApi2.Repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {
@Autowired
private BookRepo bookRepo;

    @Override
    public Book findById(Integer id) {
        Optional<Book> byId = bookRepo.findById(id);
        if(byId.isPresent()){
            return byId.get();
        }
        return null;
    }

    @Override
    public String save(Book book) {
        Book save = bookRepo.save(book);
        if(save != null){
            return "inserted successfully";
        }
        return "insertion failed";
    }

    @Override
    public String delete(Book book) {
        bookRepo.delete(book);
        return "";
    }
}
