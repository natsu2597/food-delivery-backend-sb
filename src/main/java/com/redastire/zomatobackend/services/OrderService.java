package com.redastire.zomatobackend.services;


import com.redastire.zomatobackend.dtos.OrderItemRequest;
import com.redastire.zomatobackend.dtos.OrderItemResponse;
import com.redastire.zomatobackend.dtos.OrderRequest;
import com.redastire.zomatobackend.dtos.OrderResponse;
import com.redastire.zomatobackend.models.*;
import com.redastire.zomatobackend.repository.*;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final RestaurantRepository restaurantRepository;
    private final UserService userService;
    private final MenuRepository menuRepository;

    @Transactional
    public OrderResponse createOrder(OrderRequest orderRequest) {

        System.out.println("🔥 REQUEST: " + orderRequest.getOrderItems());

        Restaurant restaurant = restaurantRepository.findById(orderRequest.getRestaurantId());
        User user = userRepository.findById(userService.getCurrentUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setRestaurant(restaurant);
        order.setUser(user);
        order.setOrderStatus(OrderStatus.PLACED);
        order.setTotalAmount(orderRequest.getTotalAmount());
        order.setCreatedAt(LocalDateTime.now());

        Order save = orderRepository.save(order);
        System.out.println("✅ SAVED ORDER ID: " + save.getId() );



        List<OrderItem> orderItems = new ArrayList<>();
        for (OrderItemRequest itemReq : orderRequest.getOrderItems()) {
            Menu menu = menuRepository.findById(itemReq.getMenuId()).orElseThrow();

            OrderItem item = new OrderItem();
            item.setOrder(save);
            item.setMenu(menu);
            item.setQuantity(itemReq.getQuantity());
            orderItems.add(item);
        }
        System.out.println("🔥 SAVED ORDER ID: " + save.getId());
        save.getOrderItems().addAll(orderItems);

        Order finalOrder = orderRepository.save(save);
        System.out.println("✅ ORDER SAVED WITH ITEMS: " + finalOrder.getOrderItems().size());



        return new OrderResponse(save.getId(),save.getRestaurant(),mapToOrderItemResponses(save.getOrderItems()),save.getOrderStatus(),save.getUser().getUsername(),save.getTotalAmount(),save.getCreatedAt());
    }

    public List<OrderResponse> getOrdersByRestaurants(Long restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId)
                .stream()
                .map(order -> new OrderResponse(order.getId(),order.getRestaurant(),mapToOrderItemResponses(order.getOrderItems()),order.getOrderStatus(),order.getUser().getUsername(),order.getTotalAmount(),order.getCreatedAt())).toList();
    }

    public List<OrderResponse> getOrdersByCurrentUser() {
        return orderRepository.findByUserId(userService.getCurrentUserId())
                .stream()
                .map(order -> new OrderResponse(order.getId(),order.getRestaurant(),mapToOrderItemResponses(order.getOrderItems()),order.getOrderStatus(),order.getUser().getUsername(),order.getTotalAmount(),order.getCreatedAt())).toList();
    }

    // 1. Single OrderItem to OrderItemResponse
    private OrderItemResponse mapToOrderItemResponse(OrderItem orderItem) {
        OrderItemResponse response = new OrderItemResponse();
        response.setId(orderItem.getId());
        response.setMenuId(orderItem.getMenu().getId());
        response.setMenuName(orderItem.getMenu().getName());
        response.setQuantity(orderItem.getQuantity());
        return response;
    }

    // 2. List<OrderItem> to List<OrderItemResponse>
    private List<OrderItemResponse> mapToOrderItemResponses(List<OrderItem> orderItems) {
        return orderItems.stream()
                .map(this::mapToOrderItemResponse)
                .collect(Collectors.toList());
    }



}
