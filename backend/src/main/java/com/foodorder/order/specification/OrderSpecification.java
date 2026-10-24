package com.foodorder.order.specification;

import com.foodorder.order.model.Order;
import com.foodorder.order.model.OrderStatus;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class OrderSpecification {

    public static Specification<Order> hasStatus(OrderStatus status) {
        return (root, query, criteriaBuilder) -> {
            if (status == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("status"), status);
        };
    }

    public static Specification<Order> belongsToCustomer(Long customerId) {
        return (root, query, criteriaBuilder) -> {
            if (customerId == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("customer").get("id"), customerId);
        };
    }

    public static Specification<Order> belongsToRestaurant(Long restaurantId) {
        return (root, query, criteriaBuilder) -> {
            if (restaurantId == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("restaurant").get("id"), restaurantId);
        };
    }

    public static Specification<Order> hasOrderDateBetween(LocalDateTime dateFrom, LocalDateTime dateTo) {
        return (root, query, criteriaBuilder) -> {
            if (dateFrom == null && dateTo == null) {
                return criteriaBuilder.conjunction();
            }
            if (dateFrom != null && dateTo != null) {
                return criteriaBuilder.between(root.get("orderDate"), dateFrom, dateTo);
            }
            if (dateFrom != null) {
                return criteriaBuilder.greaterThanOrEqualTo(root.get("orderDate"), dateFrom);
            }
            return criteriaBuilder.lessThanOrEqualTo(root.get("orderDate"), dateTo);
        };
    }

    public static Specification<Order> searchByOrderNumber(String search) {
        return (root, query, criteriaBuilder) -> {
            if (search == null || search.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            String likePattern = "%" + search.toUpperCase() + "%";
            return criteriaBuilder.like(criteriaBuilder.upper(root.get("orderNumber")), likePattern);
        };
    }
}