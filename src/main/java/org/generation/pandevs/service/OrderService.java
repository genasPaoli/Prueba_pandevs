package org.generation.pandevs.service;

import org.generation.pandevs.model.Order;
import org.generation.pandevs.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    @Autowired
    public OrderService(OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }

    //Método para allOrders()
    public List<Order> getOrders(){
        return orderRepository.findAll();

    }
    public Order createOrder(Order newOrder){
        return orderRepository.save(newOrder);
    }
}
