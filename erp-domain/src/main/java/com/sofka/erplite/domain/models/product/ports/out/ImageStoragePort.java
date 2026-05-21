package com.sofka.erplite.domain.models.product.ports.out;

import com.sofka.erplite.domain.models.product.vo.ProductImage;

public interface ImageStoragePort {
    ProductImage upload(String imageName, byte[] imageData);
    void delete(ProductImage img);
    byte[] download(ProductImage img);
}
