package com.example.order.external.client;

import com.example.order.external.request.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "PRODUCT-SERVICE/api/v1")
public interface ProductService {
    @GetMapping("/product/{productId}")
    public ProductDTO getProductById(@PathVariable Integer productId);

    @PutMapping("/updateproduct")
    public ProductDTO updateProduct(@RequestBody ProductDTO productDTO);

    @GetMapping("/getproduct")
    public List<ProductDTO> getProduct();

}
