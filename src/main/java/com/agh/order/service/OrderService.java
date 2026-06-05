package com.agh.order.service;


import com.agh.order.entity.OrderInfo;
import com.agh.order.model.OrderStatus;
import com.agh.order.repository.OrderRepository;
import com.order.events.OrderData;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {

    private final OrderEventProducer orderEventProducer;

    private final OrderRepository orderRepository;

    public OrderService(OrderEventProducer orderEventProducer, OrderRepository orderRepository) {
        this.orderEventProducer = orderEventProducer;
        this.orderRepository = orderRepository;
    }

    public OrderInfo placeOrder(OrderInfo order){
        OrderInfo save = orderRepository.save(order);

        OrderData event = OrderData.newBuilder()
                .setEventId(UUID.randomUUID().toString())
                .setProductId(save.getProductId())
                .setUserId(save.getUserId())
                .setQuantity(save.getQuantity())
                .setOrderId(save.getOrderId())
                .setType("DEBIT")
                .setPrice(save.getPrice())
                .build();

        orderEventProducer.publishOrderCreated(event);
        return save;
    }

    public OrderInfo getOrder(long orderId){
        return orderRepository.findById(orderId).orElseThrow(()->new RuntimeException("Order Not Found"));
    }

    public void cancelOrder(long orderId){
       OrderInfo order = orderRepository.findById(orderId).orElseThrow(()->new RuntimeException("Order Not found "));
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }


}
