package com.phenikaa.bookstore.repository;

import com.phenikaa.bookstore.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // JpaRepository đã có sẵn các hàm save(), findAll(), deleteById()...
}