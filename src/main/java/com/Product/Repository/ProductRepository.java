package com.Product.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Product.Entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity,Integer>{

}
