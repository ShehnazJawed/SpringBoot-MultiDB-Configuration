package com.shehnaz.service;

import com.shehnaz.entity.pd.Product;

import java.util.List;

public interface IProductService {
    public Product addProduct(Product product);
    public List<Product> getAllProducts();
}
