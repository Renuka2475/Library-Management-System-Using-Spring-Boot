package com.Library.LibraryManagemet.Repository;

import com.Library.LibraryManagemet.Bean.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface LibraryRepository extends JpaRepository<Book, Long> {


}
