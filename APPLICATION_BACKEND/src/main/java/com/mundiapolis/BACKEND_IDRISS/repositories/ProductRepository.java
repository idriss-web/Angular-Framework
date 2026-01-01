package com.mundiapolis.BACKEND_IDRISS.repositories;

import com.mundiapolis.BACKEND_IDRISS.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
