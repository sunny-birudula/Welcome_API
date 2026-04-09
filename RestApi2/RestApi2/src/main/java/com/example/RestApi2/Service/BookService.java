package com.example.RestApi2.Service;

import com.example.RestApi2.Entity.Book;

import java.util.List;

public interface BookService {
    public Book findById(Integer id);
    public String save(Book book);
    public String delete(Book book);
}
