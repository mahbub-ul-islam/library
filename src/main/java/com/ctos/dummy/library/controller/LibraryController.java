package com.ctos.dummy.library.controller;

import com.ctos.dummy.library.dto.AisleDTO;
import com.ctos.dummy.library.dto.BookDTO;
import com.ctos.dummy.library.dto.LibraryDTO;
import com.ctos.dummy.library.service.LibraryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Created by  : Mahbub
 * Date        : 11/24/2025
 * Project     : library
 * File        : LibraryController
 */
@Slf4j
@Tag(name = "Library Management", description = "Endpoints for managing libraries, aisles, and books")
@RestController
@RequestMapping("/api/v1/libraries")
@RequiredArgsConstructor
public class LibraryController {

    private final LibraryService libraryService;


    @Operation(summary = "Create a new library")
    @PostMapping
    public ResponseEntity<LibraryDTO> saveLibrary(@Valid @RequestBody LibraryDTO libraryDTO) {
        log.info("Saving new library '{}'", libraryDTO.getLibraryName());
        LibraryDTO savedLibrary = libraryService.saveLibrary(libraryDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedLibrary);
    }

    @Operation(summary = "Update an existing library")
    @PutMapping("/{id}")
    public ResponseEntity<LibraryDTO> updateLibrary(
            @Parameter(description = "ID of the library to update", example = "1") @PathVariable Integer id,
            @Valid @RequestBody LibraryDTO libraryDTO) {
        log.info("Updating library with id '{}'", id);
        LibraryDTO result = libraryService.updateLibrary(id, libraryDTO);
        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Get books by aisle and library")
    @GetMapping("/books")
    public ResponseEntity<List<BookDTO>> getBooksByAisleAndLibrary(
            @Parameter(description = "Name of the aisle", example = "NATURAL HISTORY") @RequestParam String aisleName,
            @Parameter(description = "Name of the library", example = "CENTRAL LIBRARY") @RequestParam String libraryName) {
        log.info("Fetching books for aisle '{}' in library '{}'", aisleName, libraryName);
        List<BookDTO> books = libraryService.getBooksByAisleAndLibrary(libraryName, aisleName);
        return ResponseEntity.ok(books);
    }


    @Operation(summary = "Get all libraries")
    @GetMapping
    public ResponseEntity<List<LibraryDTO>> getAllLibraries() {
        log.info("Fetching all libraries");
        List<LibraryDTO> libraries = libraryService.getAllLibraries();
        return ResponseEntity.status(HttpStatus.OK).body(libraries);
    }

    @Operation(summary = "Get aisles by library name")
    @GetMapping("/{libraryName}/aisles")
    public ResponseEntity<List<AisleDTO>> getAislesByLibrary(
            @Parameter(description = "Name of the library", example = "CENTRAL LIBRARY") @PathVariable String libraryName) {
        log.info("Fetching aisles for library '{}'", libraryName);
        return ResponseEntity.status(HttpStatus.OK).body(libraryService.getAislesByLibraryName(libraryName));
    }


    @Operation(summary = "Get books by aisle name")
    @GetMapping("/aisles/{aisleName}/books")
    public ResponseEntity<List<BookDTO>> getBooksByAisle(
            @Parameter(description = "Name of the aisle", example = "NATURAL HISTORY")
            @PathVariable String aisleName) {
        log.info("Fetching books for aisle '{}'", aisleName);
        return ResponseEntity.status(HttpStatus.OK).body(libraryService.getBooksByAisleName(aisleName));
    }

}

