package com.ctos.dummy.library.service.impl;

import com.ctos.dummy.library.dto.AisleDTO;
import com.ctos.dummy.library.dto.BookDTO;
import com.ctos.dummy.library.dto.LibraryDTO;
import com.ctos.dummy.library.exception.errors.resource.DataNotFoundException;
import com.ctos.dummy.library.mapper.LibraryMapper;
import com.ctos.dummy.library.model.Aisle;
import com.ctos.dummy.library.model.Book;
import com.ctos.dummy.library.model.Library;
import com.ctos.dummy.library.repository.AisleRepository;
import com.ctos.dummy.library.repository.BookRepository;
import com.ctos.dummy.library.repository.LibraryRepository;
import com.ctos.dummy.library.service.LibraryService;
import lombok.RequiredArgsConstructor;

import java.util.Collections;
import java.util.Optional;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Created by  : Mahbub
 * Date        : 11/24/2025
 * Project     : library
 * File        : LibraryServiceImpl
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class LibraryServiceImpl implements LibraryService {

    private final LibraryRepository libraryRepository;
    private final AisleRepository aisleRepository;
    private final BookRepository bookRepository;
    private final LibraryMapper libraryMapper;


    @Override
    public LibraryDTO saveLibrary(LibraryDTO libraryDTO) {
        Library libraryEntity = libraryMapper.toLibraryEntity(libraryDTO);
        Library saved = libraryRepository.save(libraryEntity);
        return libraryMapper.toLibraryDTO(saved);
    }


    @Override
    @Transactional
    public LibraryDTO updateLibrary(Integer libraryId, LibraryDTO libraryDTO) {
        Library existing = libraryRepository.findById(libraryId)
                .orElseThrow(() -> new DataNotFoundException("Library not found with id " + libraryId));

        existing.setLibraryName(libraryDTO.getLibraryName());

        existing.getAisles().clear();

        existing.getAisles().addAll(
                Optional.ofNullable(libraryDTO.getAisles())
                        .orElse(Collections.emptyList())
                        .stream()
                        .map(dto -> Aisle.builder()
                                .aisleName(dto.getAisleName())
                                .library(existing)
                                .books(
                                        Optional.ofNullable(dto.getBooks())
                                                .orElse(Collections.emptyList())
                                                .stream()
                                                .map(bookDTO -> Book.builder()
                                                        .bookName(bookDTO.getBookName())
                                                        .build())
                                                .collect(Collectors.toList())
                                )
                                .build()
                        )
                        .collect(Collectors.toSet())
        );


        Library updated = libraryRepository.save(existing);
        return libraryMapper.toLibraryDTO(updated);
    }


    @Override
    @Transactional(readOnly = true)
    public List<BookDTO> getBooksByAisleAndLibrary(String libraryName, String aisleName) {

        Library library = libraryRepository.findByLibraryName(libraryName)
                .orElseThrow(() -> new DataNotFoundException("Library not found with name: " + libraryName));

        Aisle aisle = aisleRepository.findByLibraryAndAisleName(library, aisleName)
                .orElseThrow(() -> new DataNotFoundException("Aisle not found with name: " + aisleName + " in library: " + libraryName));

        return aisle.getBooks().stream()
                .map(book -> BookDTO.builder()
                        .bookName(book.getBookName())
                        .build())
                .collect(Collectors.toList());

    }


    @Override
    public List<LibraryDTO> getAllLibraries() {
        return libraryRepository.findAll().stream()
                .map(libraryMapper::toLibraryDTO)
                .collect(Collectors.toList());
    }


    @Override
    public List<AisleDTO> getAislesByLibraryName(String libraryName) {

        Library library = libraryRepository.findByLibraryNameLike(libraryName).stream()
                .findFirst()
                .orElseThrow(() -> new DataNotFoundException("Library not found with name: " + libraryName));

        return aisleRepository.findByLibrary(library).stream()
                .map(libraryMapper::toAisleDTO)
                .collect(Collectors.toList());
    }


    @Override
    public List<BookDTO> getBooksByAisleName(String aisleName) {
        Aisle aisle = aisleRepository.findByAisleNameIgnoreCase(aisleName)
                .orElseThrow(() -> new DataNotFoundException("Aisle not found with name: " + aisleName));

        return bookRepository.findByAisles(aisle).stream()
                .map(libraryMapper::toBookDTO)
                .collect(Collectors.toList());
    }

}
