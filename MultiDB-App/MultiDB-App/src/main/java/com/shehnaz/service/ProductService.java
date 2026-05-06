package com.shehnaz.service;

import com.shehnaz.entity.pd.Product;
import com.shehnaz.repository.pd.IProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements IProductService{

    @Autowired
    private IProductRepository iProductRepository;

    @Override
    public Product addProduct(Product product) {
        return iProductRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return iProductRepository.findAll();
    }
}
