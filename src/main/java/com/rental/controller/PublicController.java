package com.rental.controller;

import com.rental.dto.RentalItemDTO;
import com.rental.dto.RentalItemResponseDTO;
import com.rental.dto.SearchRequestDTO;
import com.rental.dto.SearchResponseDTO;
import com.rental.service.RentalItemService;
import com.rental.service.SearchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
@Slf4j
public class PublicController {

    private final RentalItemService rentalItemService;
    private final SearchService searchService;

    @GetMapping("/home")
    public ResponseEntity<String> home() {
        log.info("Home Controller");
        return ResponseEntity.ok("Welcome to RentalSpace API");
    }

    @GetMapping("/rental-items")
    public ResponseEntity<List<RentalItemResponseDTO>> fetchAllRentalItem() {
        List<RentalItemResponseDTO> allRentalItem = rentalItemService.getAllRentalItem();
        log.info("All rental item fetched : {}", allRentalItem.size());
        return ResponseEntity.ok(allRentalItem);
    }

    @GetMapping("/get-item/{itemId}")
    public ResponseEntity<RentalItemDTO> fetchOneRentalItem(@PathVariable String itemId) {
        RentalItemDTO itemByIdAndIncrementView = rentalItemService.getItemByIdAndIncrementView(itemId);
        return new ResponseEntity<>(itemByIdAndIncrementView, HttpStatus.CREATED);
    }
}
