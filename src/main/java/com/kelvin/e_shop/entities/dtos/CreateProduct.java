package com.kelvin.e_shop.entities.dtos;

import com.kelvin.e_shop.entities.Product;
import com.kelvin.e_shop.entities.dtos.enums.CurrencyEnum;

public record CreateProduct(String title,
                            CurrencyEnum currency,
                            Double price, String description, boolean inStock) {
}
