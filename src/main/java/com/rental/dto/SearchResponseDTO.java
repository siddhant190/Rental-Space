package com.rental.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SearchResponseDTO {
    private List<RentalItemResponseDTO> items;
    private Long totalItems;
    private Integer totalPages;
    private Integer currentPage;
    private Integer pageSize;
}
