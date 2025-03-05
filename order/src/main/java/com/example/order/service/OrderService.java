package com.example.order.service;

import com.example.order.dto.OrderDTO;
import com.example.order.external.client.InventoryService;
import com.example.order.external.client.ProductService;
import com.example.order.external.decoder.CustomErrorDecoder;
import com.example.order.external.request.InventoryDTO;
import com.example.order.external.request.ProductDTO;
import com.example.order.model.Orders;
import com.example.order.repo.OrderRepo;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.weaver.ast.Or;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Slf4j
@Service
@Transactional
public class OrderService {

    private final OrderRepo orderRepo;
    private final ModelMapper modelMapper;

    //import other services
    private final ProductService productService;
    private final InventoryService inventoryService;

    public OrderService(OrderRepo orderRepo, ModelMapper modelMapper, ProductService productService, InventoryService inventoryService) {
        this.orderRepo = orderRepo;
        this.modelMapper = modelMapper;
        this.productService = productService;
        this.inventoryService = inventoryService;
    }

    public List<OrderDTO> getAllOrders() {
        List<Orders> ordersList = orderRepo.findAll();
        log.info("orderList",ordersList);
        System.out.println(ordersList);
        return modelMapper.map(ordersList, new TypeToken<List<OrderDTO>>(){
        }.getType());
    }

//        public List<ProductDTO> getAllOrders() {
//        List<ProductDTO> productList =productService.getProduct();
////        return modelMapper.map(productList, new TypeToken<List<OrderDTO>>(){
////        }.getType());
//            return productList;
//    }

    public OrderDTO saveOrder(OrderDTO orderDTO){
            log.info("Inside save order service");

            System.out.println(orderDTO);

            InventoryDTO inventoryIdRelatedToProduct=inventoryService.getInventoryById(orderDTO.getItemid());

            log.info("InventoryRelatedProduct:"+inventoryIdRelatedToProduct);
            System.out.println(inventoryIdRelatedToProduct);

            if(inventoryIdRelatedToProduct!=null){
                System.out.println(inventoryIdRelatedToProduct);

                inventoryService.reduceQuantity(inventoryIdRelatedToProduct.getId(),orderDTO.getAmount());

                orderRepo.save(modelMapper.map(orderDTO, Orders.class));
                log.info("Successfully saved order id:"+orderDTO.getId()+" with productID "+inventoryIdRelatedToProduct);
                return orderDTO;
            }return null;
    }

    public OrderDTO updateOrder(OrderDTO orderDTO){
        orderRepo.save(modelMapper.map(orderDTO, Orders.class));
        return orderDTO;
    }

    public String deleteOrder(Integer orderId) {
        orderRepo.deleteById(orderId);
        return "Order Deleted Successfully";
    }

    public OrderDTO getOrderById(Integer orderId) {
        Orders order = orderRepo.getOrdersBy(orderId);
        return modelMapper.map(order, OrderDTO.class);
    }


}
