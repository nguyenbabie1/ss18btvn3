package project.bai3.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import project.bai3.entity.Order;
import project.bai3.entity.User;
import project.bai3.respository.OrderRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Order createOrder(Order order) {

        order.setCreatedDate(LocalDateTime.now());
        order.setStatus("PENDING");

        return orderRepository.save(order);
    }

    public List<Order> getMyOrders(User user) {
        return orderRepository.findByUser(user);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order updateStatus(Long id, String status) {

        Order order = orderRepository.findById(id)
                .orElseThrow();

        order.setStatus(status);

        return orderRepository.save(order);
    }
}
