package com.example.order.external.client;

import com.example.order.external.request.InventoryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "INVENTORY-SERVICE/api/v1")
public interface InventoryService {

    @PutMapping("/reduceQuantity/{inventoryId}/{quantity}")
    ResponseEntity<Void> reduceQuantity(
            @PathVariable("inventoryId") int inventoryId,
            @PathVariable("quantity") int quantity
    );

    @GetMapping("/inventory/{inventoryId}")
    public InventoryDTO getInventoryById(@PathVariable Integer inventoryId);


}
