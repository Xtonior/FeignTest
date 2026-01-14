package kz.lab.deliveryapp.repository;

import org.springframework.data.repository.CrudRepository;

import kz.lab.deliveryapp.entity.Product;

public interface ProductRepository extends CrudRepository<Product, Long> {

}
