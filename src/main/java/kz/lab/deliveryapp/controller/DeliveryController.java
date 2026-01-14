package kz.lab.deliveryapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import kz.lab.deliveryapp.entity.Product;
import kz.lab.deliveryapp.service.DeliveryService;

@Tag(name = "Delivery")
@RestController
public class DeliveryController {

    @Autowired
    DeliveryService deliveryService;

    @PostMapping("/delivery")
    public int deliveryProduct(@RequestBody Product product) {
        return deliveryService.setProduct(product);
    }
}
