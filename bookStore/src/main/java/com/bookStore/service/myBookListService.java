package com.bookStore.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookStore.entity.myBookList;
import com.bookStore.repository.myBookRepository;

@Service
public class myBookListService {

    @Autowired
    private myBookRepository myBook;

    public void saveMyBooks(myBookList book){
        myBook.save(book);
    }
    public List<myBookList> getAllMyBooks(){
        return myBook.findAll();
    }
    public void deleteById(int id){
        myBook.deleteById(id);
    }
}
