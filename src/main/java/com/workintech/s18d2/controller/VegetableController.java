package com.workintech.s18d2.controller;

import com.workintech.s18d2.dao.VegetableRepository;
import com.workintech.s18d2.entity.Vegetable;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/workintech/vegetables")
public class VegetableController {

    private final VegetableRepository vegetableRepository;

    public VegetableController(VegetableRepository vegetableRepository) {
        this.vegetableRepository = vegetableRepository;
    }

    @GetMapping
    public List<Vegetable> getAllVegetablesAsc() {
        return vegetableRepository.findAllByOrderByPriceAsc();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Vegetable>> getById(@PathVariable Long id) {
        if (id < 0) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>("Geçersiz id.", null));
        }
        return vegetableRepository.findById(id)
                .map(veggie -> ResponseEntity.ok(
                        new ApiResponse<>("Kayıt bulundu.", veggie)))
                .orElse(ResponseEntity.status(404)
                        .body(new ApiResponse<>("Kayıt bulunamadı.", null)));
    }

    @GetMapping("/desc")
    public List<Vegetable> getAllVegetablesDesc() {
        return vegetableRepository.findAllByOrderByPriceDesc();
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Vegetable>> saveOrUpdate(@Valid @RequestBody Vegetable vegetable) {
        Vegetable savedVegetable = vegetableRepository.save(vegetable);
        ApiResponse<Vegetable> response =
                new ApiResponse<>("Vegetable başarıyla kaydedildi.", savedVegetable);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{name}")
    public ResponseEntity<List<Vegetable>> getName(@PathVariable String name) {
        List<Vegetable> vegetables = vegetableRepository.findByNameContainingIgnoreCase(name);
        return ResponseEntity.ok(vegetables);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Vegetable>> delete(@PathVariable Long id) {
        if (id < 0) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>("Geçersiz id.", null));
        }
        Optional<Vegetable> vegetable = vegetableRepository.findById(id);
        if (vegetable.isPresent()) {
            Vegetable deletedVegetable = vegetable.get();
            vegetableRepository.deleteById(id);
            return ResponseEntity.ok(
                    new ApiResponse<>("Kayıt başarıyla silindi.", deletedVegetable));
        }
        return ResponseEntity.status(404)
                .body(new ApiResponse<>("Kayıt bulunamadı.", null));
    }
}