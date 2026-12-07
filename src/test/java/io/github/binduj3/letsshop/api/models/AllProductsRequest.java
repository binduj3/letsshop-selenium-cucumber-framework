package io.github.binduj3.letsshop.api.models;


import java.util.List;

public record AllProductsRequest(String productName,
                                 Double minPrice,
                                 Double maxPrice,
                                 List<String> productCategory,
                                 List<String> productSubCategory,
                                 List<String> productFor) {

    public static AllProductsRequest byName(String productName) {
        return new AllProductsRequest(productName, null, null, List.of(), List.of(), List.of());
    }

    public static AllProductsRequest all() {
        return byName("");
    }
}
