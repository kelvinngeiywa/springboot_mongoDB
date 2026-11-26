package com.kelvin.e_shop.entities;


import com.kelvin.e_shop.entities.dtos.enums.CurrencyEnum;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Document(collection = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    private String id;
    private String title;
    private CurrencyEnum currency;
    private Double price;
    private String description;
    private boolean inStock;



}
