package com.example.order.service;

import com.example.order.dto.OrderDTO;
import com.example.order.exception.OrderProcessingException;
import com.example.order.external.client.InventoryService;
import com.example.order.external.client.ProductService;
import com.example.order.external.request.InventoryDTO;
import com.example.order.model.Orders;
import com.example.order.repo.OrderRepo;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.antlr.v4.runtime.misc.NotNull;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.kafka.core.KafkaTemplate;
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

    private final KafkaTemplate<Object, Orders> kafkaTemplate;

    private static final String TOPIC = "order-events";


    public OrderService(OrderRepo orderRepo, ModelMapper modelMapper, ProductService productService, InventoryService inventoryService, KafkaTemplate<Object, Orders> kafkaTemplate) {
        this.orderRepo = orderRepo;
        this.modelMapper = modelMapper;
        this.productService = productService;
        this.inventoryService = inventoryService;
        this.kafkaTemplate = kafkaTemplate;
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


  //@Transactional(rollbackFor = Exception.class)
    public OrderDTO saveOrder(@NotNull OrderDTO orderDTO) {
        log.info("Saving order for product ID: {}. Order details: {}", orderDTO.getItemid(), orderDTO);

        InventoryDTO inventoryDTO = inventoryService.getInventoryById(orderDTO.getItemid());
        if (inventoryDTO == null) {
            log.error("Inventory not found for product ID: {}", orderDTO.getItemid());
            throw new OrderProcessingException("Inventory not found for product ID: " + orderDTO.getItemid(),"",404);
        }

        inventoryService.reduceQuantity(inventoryDTO.getId(), orderDTO.getAmount());
        Orders order = modelMapper.map(orderDTO, Orders.class);
        Orders savedOrder = orderRepo.save(order);


        kafkaTemplate.send(TOPIC,savedOrder);
        log.info("Send to queue");
        log.info("Successfully saved order ID: {} for product ID: {}", savedOrder.getId(), inventoryDTO.getId());


        return modelMapper.map(savedOrder, OrderDTO.class);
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
