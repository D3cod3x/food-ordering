package com.foodorder.order.service;

import com.foodorder.customer.model.Customer;
import com.foodorder.customer.repository.CustomerRepository;
import com.foodorder.menu.model.MenuItem;
import com.foodorder.menu.repository.MenuItemRepository;
import com.foodorder.order.dto.CreateOrderRequest;
import com.foodorder.order.dto.OrderDTO;
import com.foodorder.order.dto.OrderMapper;
import com.foodorder.order.model.Order;
import com.foodorder.order.model.OrderItem;
import com.foodorder.order.model.OrderStatus;
import com.foodorder.order.repository.OrderRepository;
import com.foodorder.order.specification.OrderSpecification;
import com.foodorder.restaurant.model.Restaurant;
import com.foodorder.restaurant.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final RestaurantRepository restaurantRepository;
    private final MenuItemRepository menuItemRepository;
    private final OrderMapper orderMapper;

    public List<OrderDTO> getAllOrders() {
        return orderMapper.toDTOList(orderRepository.findAll());
    }

    public Page<OrderDTO> getAllOrders(
            OrderStatus status,
            Long customerId,
            Long restaurantId,
            LocalDateTime dateFrom,
            LocalDateTime dateTo,
            String search,
            Pageable pageable) {

        Specification<Order> spec = (root, query, criteriaBuilder) ->
                criteriaBuilder.conjunction();

        if (status != null) {
            spec = spec.and(OrderSpecification.hasStatus(status));
        }

        if (customerId != null) {
            spec = spec.and(OrderSpecification.belongsToCustomer(customerId));
        }

        if (restaurantId != null) {
            spec = spec.and(OrderSpecification.belongsToRestaurant(restaurantId));
        }

        if (dateFrom != null || dateTo != null) {
            spec = spec.and(OrderSpecification.hasOrderDateBetween(dateFrom, dateTo));
        }

        if (search != null && !search.isEmpty()) {
            spec = spec.and(OrderSpecification.searchByOrderNumber(search));
        }

        return orderRepository.findAll(spec, pageable)
                .map(orderMapper::toDTO);
    }

    public OrderDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        return orderMapper.toDTO(order);
    }

    public OrderDTO getOrderByOrderNumber(String orderNumber) {
        Order order = orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new RuntimeException("Order not found with orderNumber: " + orderNumber));
        return orderMapper.toDTO(order);
    }

    public List<OrderDTO> getOrdersByCustomerId(Long customerId) {
        return orderMapper.toDTOList(orderRepository.findByCustomerId(customerId));
    }

    @Transactional
    public OrderDTO createOrder(CreateOrderRequest request) {
        // Walidacja
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        // Tworzenie zamówienia
        Order order = Order.builder()
                .orderNumber("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .status(OrderStatus.PENDING)
                .orderDate(LocalDateTime.now())
                .deliveryAddress(request.getDeliveryAddress())
                .customer(customer)
                .restaurant(restaurant)
                .orderItems(new ArrayList<>())
                .build();

        // Dodawanie pozycji zamówienia
        BigDecimal totalPrice = BigDecimal.ZERO;

        for (CreateOrderRequest.OrderItemRequest itemRequest : request.getItems()) {
            MenuItem menuItem = menuItemRepository.findById(itemRequest.getMenuItemId())
                    .orElseThrow(() -> new RuntimeException("MenuItem not found"));

            if (!menuItem.getAvailable()) {
                throw new RuntimeException("MenuItem is not available: " + menuItem.getName());
            }

            BigDecimal itemPrice = menuItem.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            totalPrice = totalPrice.add(itemPrice);

            OrderItem orderItem = OrderItem.builder()
                    .quantity(itemRequest.getQuantity())
                    .price(menuItem.getPrice())
                    .order(order)
                    .menuItem(menuItem)
                    .build();

            order.getOrderItems().add(orderItem);
        }

        order.setTotalPrice(totalPrice);

        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDTO(savedOrder);
    }

    @Transactional
    public OrderDTO updateOrderStatus(Long id, OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));

        order.setStatus(status);
        Order updatedOrder = orderRepository.save(order);
        return orderMapper.toDTO(updatedOrder);
    }

    @Transactional
    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }
}