package com.farmconnect.service;

import com.farmconnect.model.Product;

@FunctionalInterface
public interface ProductFilter {

    boolean test(Product product);

}
