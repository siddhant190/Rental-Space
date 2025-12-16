package com.rental.controller;

import com.rental.dto.RentalItemResponseDTO;
import com.rental.dto.SearchRequestDTO;
import com.rental.dto.SearchResponseDTO;
import com.rental.service.SearchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public/search")
@RequiredArgsConstructor
@Slf4j
public class SearchController {

    private final SearchService searchService;

    @GetMapping("/items")
    public ResponseEntity<SearchResponseDTO> searchItems(@RequestBody SearchRequestDTO request) {
        log.info("Searching items with request: {}", request);
        SearchResponseDTO response = searchService.searchItems(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/popular")
    public ResponseEntity<List<RentalItemResponseDTO>> getPopularItems(
            @RequestParam(defaultValue = "10") int limit) {
        log.info("Fetching popular items with limit: {}", limit);
        List<RentalItemResponseDTO> items = searchService.getPopularItems(limit);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/nearby")
    public ResponseEntity<List<RentalItemResponseDTO>> getNearbyItems(
            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam(defaultValue = "10") double radiusKm,
            @RequestParam(defaultValue = "20") int limit) {
        log.info("Fetching nearby items for location: {}, {} with radius: {}km", latitude, longitude, radiusKm);
        List<RentalItemResponseDTO> items = searchService.getNearbyItems(latitude, longitude, radiusKm, limit);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/suggestions")
    public ResponseEntity<List<String>> getSearchSuggestions(@RequestParam String query) {
        log.info("Getting search suggestions for: {}", query);
        // Implement suggestions logic based on popular searches or categories
        return ResponseEntity.ok(List.of());
    }
}
