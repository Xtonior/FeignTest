package kz.lab.deliveryapp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import kz.lab.deliveryapp.entity.Product;

@FeignClient(
    name = "delivery",
    url = "${delivery.url}"
)
public interface DeliveryClient {
    @PostMapping("/delivery")
    public int deliveryProduct(@RequestBody Product product);
}
