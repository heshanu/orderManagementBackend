package com.example.order.external.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class ProductDTO {
        private int id;
        private String productName;
        private String description;
        private int forSale;

}
