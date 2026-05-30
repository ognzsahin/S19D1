package com.workintech.s18d2.controller;


import com.workintech.s18d2.entity.Fruit;
import com.workintech.s18d2.services.FruitService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/fruit")
public class FruitController {
    private final FruitService fruitService;

    public FruitController(FruitService fruitService) {
        this.fruitService = fruitService;
    }

    @GetMapping
    public List<Fruit> getAllFruitsAsc() {
        return fruitService.getByPriceAsc();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Fruit>> getById(@PathVariable long id) {
        if (id < 0) {
            return ResponseEntity.badRequest().body(new ApiResponse<>("Geçersiz id.", null));
        }


        //PathVarible olarak id değeri veritabanında yoksa api hata döndürmelidir.
        // bunu -->>  findById(...).orElse(...) ile yönetiyoruz.
        //İstenen şey:  1.id geldi. /   2.ama veritabanında böyle bir kayıt yok.    /   3.API hata döndürmeli


        Fruit fruit = fruitService.getById(id);
        if (fruit != null) {
            return ResponseEntity.ok(new ApiResponse<>("Kayıt bulundu.", fruit));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Kayıt bulunamadı.", null));
    }
    @GetMapping("/desc")
    public List<Fruit> getAllFruitsDesc() {
        return fruitService.getByPriceDesc();
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Fruit>> saveOrUpdate(@Valid @RequestBody Fruit fruit) {
        Fruit savedFruit = fruitService.save(fruit);
        ApiResponse<Fruit> response = new ApiResponse<>("Meyve başarıyla kaydedildi.", savedFruit);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Fruit>> getName(@PathVariable String name) {
        List<Fruit> fruits = fruitService.searchByName(name);
        return ResponseEntity.ok(fruits);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Fruit> delete(@PathVariable long id) {

        if (id < 0) {
            return ResponseEntity.badRequest().build();
        }
        Fruit deletedFruit = fruitService.delete(id);
        if (deletedFruit != null) {
            return ResponseEntity.ok(deletedFruit);
        }
        return ResponseEntity.notFound().build();

        //1. Önce fruit’u bulur.
        //2. Varsa onu deletedFruit olarak saklar.
        //3. Sonra siler.
        //4. Silinen nesneyi response olarak döner.
    }


}


//FruitController Bitti.