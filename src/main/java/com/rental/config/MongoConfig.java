package com.rental.config;

import com.rental.entity.RentalItem;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.index.Index;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexType;
import org.springframework.data.mongodb.core.index.GeospatialIndex;

@Configuration
public class MongoConfig {

    @Bean
    public CommandLineRunner createIndexes(MongoTemplate mongoTemplate) {
        return args -> {
            // Text index for full-text search
            mongoTemplate.indexOps(RentalItem.class)
                    .createIndex(
                            new Index().on("title", org.springframework.data.domain.Sort.Direction.ASC)
                                    .on("description", org.springframework.data.domain.Sort.Direction.ASC)
                                    .on("category", org.springframework.data.domain.Sort.Direction.ASC)
                                    .on("subCategory", org.springframework.data.domain.Sort.Direction.ASC)
                                    .named("text_search_index")
                    );

            // Geospatial index for location-based search
            mongoTemplate.indexOps(RentalItem.class)
                    .createIndex(
                            new GeospatialIndex("location").typed(GeoSpatialIndexType.GEO_2DSPHERE)
                    );

            // Compound indexes for filtering
            mongoTemplate.indexOps(RentalItem.class)
                    .createIndex(
                            new Index().on("status", org.springframework.data.domain.Sort.Direction.ASC)
                                    .on("category", org.springframework.data.domain.Sort.Direction.ASC)
                                    .on("price", org.springframework.data.domain.Sort.Direction.ASC)
                                    .named("filter_index")
                    );

            // Location-based compound index
            mongoTemplate.indexOps(RentalItem.class)
                    .createIndex(
                            new Index().on("city", org.springframework.data.domain.Sort.Direction.ASC)
                                    .on("state", org.springframework.data.domain.Sort.Direction.ASC)
                                    .on("status", org.springframework.data.domain.Sort.Direction.ASC)
                                    .named("location_index")
                    );
        };
    }
}
