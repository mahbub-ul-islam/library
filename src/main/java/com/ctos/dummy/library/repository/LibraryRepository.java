package com.ctos.dummy.library.repository;

import com.ctos.dummy.library.model.Library;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Created by  : Mahbub
 * Date        : 11/24/2025
 * Project     : library
 * File        : LibraryRepository
 */
@Repository
public interface LibraryRepository extends JpaRepository<Library, Integer> {

    @Query("SELECT l FROM Library l WHERE l.libraryName LIKE %:name%")
    List<Library> findByLibraryNameLike(@Param("name") String name);

    Optional<Library> findByLibraryName(String libraryName);
}
