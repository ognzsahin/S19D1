package com.workintech.s18d2.services;

import com.workintech.s18d2.entity.Vegetable;
import java.util.List;
import java.util.Optional;

public interface VegetableService {
    List<Vegetable> findAllByOrderByPriceAsc();
    List<Vegetable> findAllByOrderByPriceDesc();

    Optional<Vegetable> findById(long id);

    Vegetable saveOrUpdate(Vegetable vegetable);

    List<Vegetable> searchByName(String name);

    void deleteById(long id);
}
