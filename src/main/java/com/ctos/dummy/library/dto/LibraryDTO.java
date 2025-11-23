package com.ctos.dummy.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Created by  : Mahbub
 * Date        : 11/24/2025
 * Project     : library
 * File        : LibraryDTO
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LibraryDTO {

    @NotBlank(message = "Library name is required")
    @Size(max = 100, message = "Library name must not exceed 100 characters")
    private String libraryName;

    @NotEmpty(message = "Library must contain at least one aisle")
    private List<AisleDTO> aisles;
}

