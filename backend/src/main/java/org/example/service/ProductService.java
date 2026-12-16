package org.example.service;


import org.example.entity.Product;
import org.example.exceptionhandling.ApiException;
import org.example.repository.ProductRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository products;

    public ProductService(ProductRepository products) { this.products = products; }

    public List<Product> findAll() { return products.findAll(Sort.by("name")); }

    public List<Product> findLowStock() { return products.findLowStock(); }


    public Product create(Product product) {
        product.setId(null);
        return products.save(product);
    }

    public Product update(Long id, Product in) {
        Product p = findById(id);
        p.setName(in.getName());
        p.setCategory(in.getCategory());
        p.setSupplier(in.getSupplier());
        p.setSupplierEmail(in.getSupplierEmail());
        p.setQuantity(in.getQuantity());
        p.setReorderLevel(in.getReorderLevel());
        return products.save(p);
    }

    public Product findById(Long id) {
        return products.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Product not found."));
    }

    public void delete(Long id) {
        findById(id);
        products.deleteById(id);
    }
}