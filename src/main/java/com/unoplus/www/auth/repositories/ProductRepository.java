package com.unoplus.www.auth.repositories;

import com.unoplus.www.auth.domain.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
