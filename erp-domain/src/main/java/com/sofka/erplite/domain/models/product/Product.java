package com.sofka.erplite.domain.models.product;


import com.sofka.erplite.domain.shared.ddd.AggregateRoot;
import com.sofka.erplite.domain.models.product.events.ProductCreated;
import com.sofka.erplite.domain.models.product.events.ProductDeactivated;
import com.sofka.erplite.domain.models.product.events.ProductUpdated;
import com.sofka.erplite.domain.models.product.events.StockChanged;
import com.sofka.erplite.domain.models.product.vo.*;
import com.sofka.erplite.domain.shared.helper.Preconditions;
import com.sofka.erplite.domain.shared.vo.AuditInfo;
import com.sofka.erplite.domain.shared.vo.Money;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Product Aggregate Root.
 * Manages product information including pricing, stock, and category.
 */
@Getter
public class Product extends AggregateRoot<ProductId> {

    private SKU sku;
    private ProductName name;
    private String description;
    private Money price;
    private Stock stock;
    private CategoryReference category;
    private ProductImage image;
    private boolean active;
    private AuditInfo auditInfo;

    protected Product() {
        super(null);
    }

    private Product(
            ProductId id,
            SKU sku,
            ProductName name,
            String description,
            Money price,
            Stock stock,
            CategoryReference category,
            ProductImage image,
            boolean active,
            AuditInfo auditInfo
    ) {
        super(id);
        this.sku = sku;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.category = category;
        this.image = image;
        this.active = active;
        this.auditInfo = auditInfo;
    }


    public static Product create(
            SKU sku,
            ProductName name,
            String description,
            Money price,
            Stock stock,
            CategoryReference category,
            ProductImage image,
            String createdBy
    ) {
        validatePrice(price);

        ProductId productId = ProductId.generate();
        Instant now = Instant.now();
        AuditInfo auditInfo = AuditInfo.create(createdBy, now);

        Product product = new Product(
                productId,
                sku,
                name,
                description,
                price,
                stock,
                category,
                image,
                true,
                auditInfo
        );

        product.registerEvent(new ProductCreated(
                productId,
                sku,
                name,
                price,
                now,
                description,
                stock,
                category,
                image,
                true
        ));

        return product;
    }


    public void update(
            ProductName name,
            String description,
            Money price,
            CategoryReference category,
            ProductImage image
    ) {
        validatePrice(price);

        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.image = image;
        this.auditInfo = this.auditInfo.updateTimestamp();

        registerEvent(new ProductUpdated(this.id, Instant.now()));
    }


    public void incrementStock(int quantity, String reason) {
        Preconditions.requireNonBlankArgument(reason, "Reason for stock increment cannot be null or blank");
        Integer oldStock = this.stock.value();
        this.stock = this.stock.increment(quantity);
        this.auditInfo = this.auditInfo.updateTimestamp();

        registerEvent(new StockChanged(
                this.id,
                oldStock,
                this.stock.value(),
                reason,
                Instant.now()
        ));
    }


    public void decrementStock(int quantity, String reason) {
        Preconditions.requireNonBlankArgument(reason, "Reason for stock increment cannot be null or blank");
        Integer oldStock = this.stock.value();
        this.stock = this.stock.decrement(quantity);
        this.auditInfo = this.auditInfo.updateTimestamp();

        registerEvent(new StockChanged(
                this.id,
                oldStock,
                this.stock.value(),
                reason,
                Instant.now()
        ));
    }


    public void changePrice(Money newPrice) {
        validatePrice(newPrice);

        this.price = newPrice;
        this.auditInfo = this.auditInfo.updateTimestamp();

        registerEvent(new ProductUpdated(this.id, Instant.now()));
    }


    public void deactivate() {
        if (!this.active) {
            throw new IllegalStateException("Product is already deactivated");
        }

        this.active = false;
        this.auditInfo = this.auditInfo.updateTimestamp();

        registerEvent(new ProductDeactivated(this.id, Instant.now()));
    }


    public void activate() {
        if (this.active) {
            throw new IllegalStateException("Product is already active");
        }

        this.active = true;
        this.auditInfo = this.auditInfo.updateTimestamp();

        registerEvent(new ProductUpdated(this.id, Instant.now()));
    }


    public boolean hasAvailableStock(int requiredQuantity) {
        return this.active && this.stock.hasAvailable(requiredQuantity);
    }

    private static void validatePrice(Money price) {
        if (price == null) {
            throw new IllegalArgumentException("Price cannot be null");
        }
        if (price.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }
    }
}