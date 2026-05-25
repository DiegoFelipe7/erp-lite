package com.sofka.erplite.infrastructure.adapter.jpa.product;

import com.sofka.erplite.domain.models.product.Product;
import com.sofka.erplite.domain.models.product.vo.*;
import com.sofka.erplite.domain.shared.vo.AuditInfo;
import com.sofka.erplite.domain.shared.vo.Money;
import org.mapstruct.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Currency;

@Mapper(componentModel = "spring")
public interface ProductMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(source = "sku.value", target = "sku")
    @Mapping(source = "name.value", target = "name")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "price.amount", target = "price")
    @Mapping(source = "stock.value", target = "stock")
    @Mapping(source = "category.categoryId", target = "categoryId")
    @Mapping(source = "image.imageUrl", target = "imageUrl")
    @Mapping(source = "active", target = "active")
    @Mapping(source = "auditInfo.createdAt", target = "createdAt", qualifiedByName = "instantToLocalDateTime")
    @Mapping(source = "auditInfo.updatedAt", target = "updatedAt", qualifiedByName = "instantToLocalDateTime")
    ProductEntity toEntity(Product domain);


    default Product toDomain(ProductEntity entity) {
        if (entity == null) {
            return null;
        }

        try {
            var constructor = Product.class.getDeclaredConstructor(
                    ProductId.class, SKU.class, ProductName.class, String.class,
                    Money.class, Stock.class, CategoryReference.class, ProductImage.class,
                    boolean.class, AuditInfo.class
            );
            constructor.setAccessible(true);

            return constructor.newInstance(
                    ProductId.of(entity.getId()),
                    SKU.of(entity.getSku()),
                    ProductName.of(entity.getName()),
                    entity.getDescription(),
                    Money.of(entity.getPrice(), Currency.getInstance("USD")),
                    Stock.of(entity.getStock()),
                    entity.getCategoryId() != null ? CategoryReference.of(entity.getCategoryId()) : null,
                    entity.getImageUrl() != null ? ProductImage.of(entity.getImageUrl()) : null,
                    entity.isActive(),
                    new AuditInfo(
                            "system",
                            entity.getCreatedAt().toInstant(ZoneOffset.UTC),
                            entity.getUpdatedAt().toInstant(ZoneOffset.UTC)
                    )
            );
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to reconstitute ProductRoot from ProductEntity", e);
        }
    }



    @Named("instantToLocalDateTime")
    default LocalDateTime instantToLocalDateTime(Instant instant) {
        if (instant == null) {
            return null;
        }
        return LocalDateTime.ofInstant(instant, ZoneOffset.UTC);
    }

}
