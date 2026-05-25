package com.sofka.erplite.common.constants;

import lombok.NoArgsConstructor;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public class CacheConstants {


    public static final String CACHE_PRODUCTS_BY_ID = "products:byId::";
    public static final String CACHE_PRODUCTS_BY_SKU = "products:bySku::";
    public static final String CACHE_PRODUCTS_BY_CATEGORY = "products:byCategory::";
    public static final String CACHE_PRODUCTS_ACTIVE = "products:active::all::";


    public static final String CACHE_CATALOGS_BY_TYPE = "catalogs:byType::";
    public static final String CACHE_CATALOGS_ITEMS = "catalogs:items::";
}
