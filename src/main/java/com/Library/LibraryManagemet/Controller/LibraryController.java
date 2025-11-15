package com.Library.LibraryManagemet.Controller;

import com.Library.LibraryManagemet.Bean.Book;
import com.Library.LibraryManagemet.Service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class LibraryController {

    private LibraryService libraryService;
    @Autowired
    private LibraryController(LibraryService libraryService){
        this.libraryService=libraryService;
    }
    @GetMapping
    public List<Book> print(){
        System.out.println(libraryService.getAllBooks());

        return libraryService.getAllBooks();
    }

}
