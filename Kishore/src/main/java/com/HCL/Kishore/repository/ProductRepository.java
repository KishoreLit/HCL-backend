package com.HCL.Kishore.repository;

import com.HCL.Kishore.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository

        extends JpaRepository<Product, Integer> {

}