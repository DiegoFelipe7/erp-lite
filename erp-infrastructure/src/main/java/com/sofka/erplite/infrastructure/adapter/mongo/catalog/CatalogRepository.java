package com.sofka.erplite.infrastructure.adapter.mongo.catalog;

import com.sofka.erplite.domain.shared.enums.CatalogType;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CatalogRepository extends MongoRepository<CatalogDocument, String> {
    Optional<CatalogDocument> findByCatalogType(CatalogType type);

}