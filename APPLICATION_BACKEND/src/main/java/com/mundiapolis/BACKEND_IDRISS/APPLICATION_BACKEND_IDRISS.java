package com.mundiapolis.BACKEND_IDRISS;

import com.mundiapolis.BACKEND_IDRISS.entities.Product;
import com.mundiapolis.BACKEND_IDRISS.services.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@AllArgsConstructor
@SpringBootApplication
public class APPLICATION_BACKEND_IDRISS {

    public static void main(String[] args) {
        SpringApplication.run(APPLICATION_BACKEND_IDRISS.class, args);
    }

    private ProductService productService;

    @Bean
    CommandLineRunner init(ProductService productService) {
        return args -> {
            productService.addProduct(new Product(null, "computer", 2300, true));
            productService.addProduct(new Product(null, "printer", 1200, false));
            productService.addProduct(new Product(null, "smart phone", 1100, true));

            List<Product> products = productService.findAll();
            for (Product p : products) {
                System.out.println(p.toString());
            }
        };
    }
}
