package com.ctos.dummy.library.repository;

import com.ctos.dummy.library.model.Aisle;
import com.ctos.dummy.library.model.Library;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Created by  : Mahbub
 * Date        : 11/24/2025
 * Project     : library
 * File        : Aisle
 */
@Repository
public interface AisleRepository extends JpaRepository<Aisle, Integer> {

    List<Aisle> findByLibrary(Library libraryId);

    Optional<Aisle> findByAisleNameIgnoreCase(String isleName);

    Optional<Aisle> findByLibraryAndAisleName(Library library, String aisleName);

}
