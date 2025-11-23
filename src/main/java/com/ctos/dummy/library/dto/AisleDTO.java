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
 * File        : AisleDTO
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AisleDTO {

    @NotBlank(message = "Aisle name is required")
    @Size(max = 50, message = "Aisle name must not exceed 50 characters")
    private String aisleName;

    @NotEmpty(message = "Aisle must contain at least one book")
    private List<BookDTO> books;
}
