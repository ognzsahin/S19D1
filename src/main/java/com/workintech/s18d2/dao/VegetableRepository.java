package com.workintech.s18d2.dao;

import com.workintech.s18d2.entity.Vegetable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VegetableRepository extends JpaRepository<Vegetable, Long> {
    List<Vegetable> findAllByOrderByPriceAsc();
    List<Vegetable> findAllByOrderByPriceDesc();
    List<Vegetable> findByNameContainingIgnoreCase(String name);
}

//Spring Data JPA’da yazdığımız VegetableRepository arayüzü,
// JpaRepository’den türediği için zaten bu CRUD işlemlerini otomatik olarak sağlar.