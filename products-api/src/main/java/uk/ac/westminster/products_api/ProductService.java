package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {



    // Get all products
    public List<Product> getAllProducts() {
    }

    public Product addProduct(Product product) {
    }

    }

    // Delete a product by ID
    public void deleteProduct(Long id) {
    }

    public List<Product> findByName(String name) {
                .filter(p -> p.getName().contains(name))
                .toList();
    }
}