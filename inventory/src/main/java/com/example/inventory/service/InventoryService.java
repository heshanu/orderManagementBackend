package com.example.inventory.service;

import com.example.inventory.dto.InventoryDTO;
import com.example.inventory.model.Inventory;
import com.example.inventory.repo.InventoryRepo;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional

public class InventoryService {
    @Autowired
    private InventoryRepo inventoryRepo;

    @Autowired
    private ModelMapper modelMapper;

    public List<InventoryDTO> getAllInventory() {
        List<Inventory> inventoryList = inventoryRepo.findAll();
        return modelMapper.map(inventoryList, new TypeToken<List<InventoryDTO>>(){}.getType());
    }

    public InventoryDTO saveInventory(InventoryDTO inventoryDTO){
        inventoryRepo.save(modelMapper.map(inventoryDTO, Inventory.class));
        return inventoryDTO;
    }

    public InventoryDTO updateInventory(InventoryDTO inventoryDTO){
        inventoryRepo.save(modelMapper.map(inventoryDTO, Inventory.class));
        return inventoryDTO;
    }

    public String deleteInventory(Integer inventoryId) {
        inventoryRepo.deleteById(inventoryId);
        return "Inventory Deleted Successfully";
    }

    public InventoryDTO getInventoryById(Integer inventoryId) {
        //Inventory inventory = inventoryRepo.getInventoriesBy(inventoryId);
        Optional<Inventory> inventory=inventoryRepo.findById(inventoryId);
        return modelMapper.map(inventory, InventoryDTO.class);
    }

    public void reducedQuantityByValue(int inventoryId, int quantity) {
        Optional<Inventory> selectedInventory = inventoryRepo.findById(inventoryId);
        if (selectedInventory.isPresent()) {
            int selectedItemQuantity = selectedInventory.get().getQuantity();
            if (selectedItemQuantity >= quantity) {
                int updatedQuantity = selectedItemQuantity - quantity;
                selectedInventory.get().setQuantity(updatedQuantity);
                inventoryRepo.save(selectedInventory.get()); // Save the updated inventory
            } else {
                // Handle the case where there is not enough inventory
                throw new IllegalArgumentException("Not enough inventory available for product ID: " + inventoryId);
            }
        } else {
            // Handle the case where the product ID does not exist
            throw new IllegalArgumentException("Product ID not found: " + inventoryId);
        }
    }
}


