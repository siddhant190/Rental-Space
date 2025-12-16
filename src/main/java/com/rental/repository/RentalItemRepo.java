package com.rental.repository;

import com.rental.entity.RentalItem;
import com.rental.enums.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

import java.util.List;

@EnableMongoRepositories
@EnableMongoAuditing
public interface RentalItemRepo extends MongoRepository<RentalItem, String> {

    List<RentalItem> findAllByUserId(String userId);
    Page<RentalItem> findByStatus(Status status, Pageable pageable);
}
