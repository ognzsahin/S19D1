package com.workintech.s18d2.services;

import com.workintech.s18d2.dao.VegetableRepository;
import com.workintech.s18d2.entity.Vegetable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VegetableServiceImpl implements VegetableService {

    private final VegetableRepository vegetableRepository;

    //Dependency Injection
    public VegetableServiceImpl(VegetableRepository vegetableRepository) {
        this.vegetableRepository = vegetableRepository;
    }

    @Override
    public List<Vegetable> findAllByOrderByPriceAsc() {
        return List.of();
    }

    @Override
    public List<Vegetable> findAllByOrderByPriceDesc() {
        return List.of();
    }

    @Override
    public Optional<Vegetable> findById(long id) {
        return Optional.empty();
    }

    @Override
    public Vegetable saveOrUpdate(Vegetable vegetable) {
        return null;
    }

    @Override
    public List<Vegetable> searchByName(String name) {
        return List.of();
    }

    @Override
    public void deleteById(long id) {
        vegetableRepository.deleteById(id);
    }
}
