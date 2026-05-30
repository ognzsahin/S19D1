package com.workintech.s18d2.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "vegetable", schema = "fsweb")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vegetable {

    @Id
    @NotNull
    private long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @NotNull
    @PositiveOrZero
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @NotNull
    @Column(nullable = false)
    private boolean grownOnTree;
}