package kz.lab.deliveryapp.service;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kz.lab.deliveryapp.client.DeliveryClient;
import kz.lab.deliveryapp.entity.Product;
import kz.lab.deliveryapp.repository.ProductRepository;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    @Autowired
    DeliveryClient deliveryClient;

    public Product setProduct(Product product) {
        // должен вернуть 7, если все работает
        int delRes = deliveryClient.deliveryProduct(product);

        if (Objects.isNull(product.getAddress())
                || product.getAddress().equalsIgnoreCase("")) {
            // для проверки работоспособности главное просто впихгуть это 7 куда-нибудь
            product.setAddress(Integer.toString(delRes));
        }
        productRepository.save(product);

        return product;
    }

    public Product updateProduct(Product product, Long id) {
        Product settingProd = productRepository.findById(id).get();

        if (Objects.nonNull(product.getName())
                && !product.getName().equalsIgnoreCase("")) {
            settingProd.setName(product.getName());
        }

        if (Objects.nonNull(product.getAddress())
                && !product.getAddress().equalsIgnoreCase("")) {
            settingProd.setName(product.getAddress());
        }

        if (Objects.nonNull(product.getPrice())
                && product.getPrice() > 0) {
            settingProd.setPrice(product.getPrice());
        }

        return productRepository.save(settingProd);
    }

    public List<Product> fetchProductsList() {
        return (List<Product>) productRepository.findAll();
    }

    public void deleteProductById(Long id) {
        productRepository.deleteById(id);
    }
}
