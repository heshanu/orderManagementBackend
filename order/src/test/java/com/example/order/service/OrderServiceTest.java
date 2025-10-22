package com.example.order.service;
import com.example.order.dto.OrderDTO;
import com.example.order.repo.OrderRepo;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.modelmapper.ModelMapper;

import java.util.Arrays;
import java.util.List;

class OrderServiceTest {
    @Mock
    private OrderRepo orderRepo;
    @Mock
    private ModelMapper modelMapper;

    @Mock
    private OrderService orderService;

    /*
    * private int id;
    @NotNull(message = "Item ID cannot be null")
    private int itemid;
    private String orderDate;
    private int amount;*/

    @Test
    void getAllOrders() {
        List<OrderDTO> mockOrders= Arrays.asList(
                new OrderDTO(1,1,"1/1/1",10),
                new OrderDTO(1,1,"1/1/1",10)
        );
    }
}