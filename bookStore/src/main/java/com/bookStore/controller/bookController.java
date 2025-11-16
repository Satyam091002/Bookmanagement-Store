package com.bookStore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.bookStore.entity.book;
import com.bookStore.entity.myBookList;
import com.bookStore.service.bookService;
import com.bookStore.service.myBookListService;

@Controller
public class bookController {

    @Autowired
    private bookService service;

    @Autowired
    private myBookListService myBookService;
    @GetMapping("/")
    public String home(){
        return "home";
    }

    @GetMapping("/book_register")
    public String bookReg(){
        return "book_register";
    }
    @GetMapping("/available_books")
    public ModelAndView getAllbooks(){
        List<book> list =service.getAllBooks();
        // ModelAndView m= new ModelAndView();
        // m.setViewName("bookList");
        // m.addObject("book", list);
        // return m;
        return new ModelAndView("bookList","book",list);

    }
   @GetMapping("/myBooks")
public String getMyBooks(Model model){
    List<myBookList> list = myBookService.getAllMyBooks();
    model.addAttribute("book", list);
    return "myBooks";
}
    @PostMapping("/save")
    public String addBook(@ModelAttribute book b){
        service.save(b);
        return "redirect:/available_books";
        
    }
    @RequestMapping("/myList/{id}")
        public String getMyList(@PathVariable("id") int id){
            book b= service.getBookById(id);
            myBookList mb = new myBookList(b.getId(), b.getName(), b.getAuthor(), b.getPrice());
            myBookService.saveMyBooks(mb);
            return "redirect:/myBooks";
        }

        @RequestMapping("/editBook/{id}")
        public String editBook(@PathVariable("id")int id , Model model){
            book b= service.getBookById(id);
            model.addAttribute("book", b);
            return "bookEdit";
        }
        @RequestMapping("/deleteBook/{id}")
        public String deleteBook(@PathVariable("id") int id){
            service.deleteById(id);
            return "redirect:/available_books";
        }
    
}
