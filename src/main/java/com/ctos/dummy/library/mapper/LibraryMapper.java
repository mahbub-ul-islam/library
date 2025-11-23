package com.ctos.dummy.library.mapper;

import com.ctos.dummy.library.dto.AisleDTO;
import com.ctos.dummy.library.dto.BookDTO;
import com.ctos.dummy.library.dto.LibraryDTO;
import com.ctos.dummy.library.model.Aisle;
import com.ctos.dummy.library.model.Book;
import com.ctos.dummy.library.model.Library;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by  : Mahbub
 * Date        : 11/24/2025
 * Project     : library
 * File        : LibraryMapper
 */
@Component
public class LibraryMapper {

    public BookDTO toBookDTO(Book book) {
        return BookDTO.builder()
                .bookName(book.getBookName())
                .build();
    }

    public Book toBookEntity(BookDTO dto) {
        return Book.builder()
                .bookName(dto.getBookName())
                .build();
    }



    public AisleDTO toAisleDTO(Aisle aisle) {
        List<BookDTO> books = Optional.ofNullable(aisle.getBooks())
                .orElse(Collections.emptyList())
                .stream()
                .map(this::toBookDTO)
                .collect(Collectors.toList());

        return AisleDTO.builder()
                .aisleName(aisle.getAisleName())
                .books(books)
                .build();
    }

    public Aisle toAisleEntity(AisleDTO dto) {
        List<Book> books = Optional.ofNullable(dto.getBooks())
                .orElse(Collections.emptyList())
                .stream()
                .map(this::toBookEntity)
                .collect(Collectors.toList());

        return Aisle.builder()
                .aisleName(dto.getAisleName())
                .books(books)
                .build();
    }



    public LibraryDTO toLibraryDTO(Library library) {
        List<AisleDTO> aisles = Optional.ofNullable(library.getAisles())
                .orElse(Collections.emptyList())
                .stream()
                .map(this::toAisleDTO)
                .collect(Collectors.toList());

        return LibraryDTO.builder()
                .libraryName(library.getLibraryName())
                .aisles(aisles)
                .build();
    }

    public Library toLibraryEntity(LibraryDTO dto) {
        Library library = Library.builder()
                .libraryName(dto.getLibraryName())
                .build();

        List<Aisle> aisles = Optional.ofNullable(dto.getAisles())
                .orElse(Collections.emptyList())
                .stream()
                .map(this::toAisleEntity)
                .peek(a -> a.setLibrary(library))
                .collect(Collectors.toList());

        library.setAisles(aisles);
        return library;
    }

}

