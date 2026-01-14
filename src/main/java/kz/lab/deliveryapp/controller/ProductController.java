package kz.lab.deliveryapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import kz.lab.deliveryapp.entity.Product;
import kz.lab.deliveryapp.service.ProductService;

@RestController
public class ProductController {
    @Autowired
    ProductService productService;

    @PostMapping("/products")
    public Product saveProduct(@RequestBody Product product) {
        return productService.setProduct(product);
    }

    @GetMapping("/products")
    public List<Product> fetchProductsList() {
        return productService.fetchProductsList();
    }

    @PutMapping("/products/{id}")
    public Product putMethodName(@PathVariable Long id, @RequestBody Product product) {
        return productService.updateProduct(product, id);
    }

    @DeleteMapping("/products/{id}")
    public String deleteProductById(@PathVariable Long id) {
        productService.deleteProductById(id);
        return "Deleted";
    }
}
