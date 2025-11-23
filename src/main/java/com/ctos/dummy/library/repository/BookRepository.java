package com.ctos.dummy.library.repository;

import com.ctos.dummy.library.model.Aisle;
import com.ctos.dummy.library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Created by  : Mahbub
 * Date        : 11/24/2025
 * Project     : library
 * File        : BookRepository
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    List<Book> findByAisles(Aisle aisle);
}
