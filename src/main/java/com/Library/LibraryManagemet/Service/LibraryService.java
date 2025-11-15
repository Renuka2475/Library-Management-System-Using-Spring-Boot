package com.Library.LibraryManagemet.Service;

import com.Library.LibraryManagemet.Bean.Book;
import com.Library.LibraryManagemet.Repository.LibraryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class LibraryService {

    List<Book> books = List.of(
            new Book(123, "java", "renuka", new Date(24-07-2023)),
            new Book(234, "python", "Dega", new Date(11-11-11)),
            new Book( 345, "SQL", "Vanitha", new Date(03-12-2004))
                              );


    private final LibraryRepository LibraryRepository;
    @Autowired
    public LibraryService(LibraryRepository libraryRepository) {
        this.LibraryRepository = libraryRepository;
    }

    public List<Book> getAllBooks(){
        return LibraryRepository.findAll();
    }


}
