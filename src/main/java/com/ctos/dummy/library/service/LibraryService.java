package com.ctos.dummy.library.service;

import com.ctos.dummy.library.dto.AisleDTO;
import com.ctos.dummy.library.dto.BookDTO;
import com.ctos.dummy.library.dto.LibraryDTO;

import java.util.List;

/**
 * Created by  : Mahbub
 * Date        : 11/24/2025
 * Project     : library
 * File        : LibraryService
 */

public interface LibraryService {

    LibraryDTO saveLibrary(LibraryDTO libraryDTO);

    LibraryDTO updateLibrary(Integer libraryId, LibraryDTO libraryDTO);

    List<BookDTO> getBooksByAisleAndLibrary(String libraryName, String aisleName);

    List<LibraryDTO> getAllLibraries();

    List<AisleDTO> getAislesByLibraryName(String libraryName);

    List<BookDTO> getBooksByAisleName(String aisleName);
}
