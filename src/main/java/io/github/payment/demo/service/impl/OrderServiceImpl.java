package io.github.payment.demo.service.impl;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.db.convert.order.OrderEntityConvert;
import io.github.payment.demo.db.entity.order.OrderEntity;
import io.github.payment.demo.db.repository.order.OrderRepository;
import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.interfaces.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * Default order domain service backed by JPA.
 */
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    /**
     * Gets an order by id.
     */
    @Override
    public Order getById(long id) {
        return orderRepository.findById(id)
                .map(OrderEntityConvert::toDomain)
                .orElse(null);
    }

    /**
     * Gets an order by business order number.
     */
    @Override
    public Order getByOrderNo(String orderNo) {
        return orderRepository.findByOrderNo(orderNo)
                .map(OrderEntityConvert::toDomain)
                .orElse(null);
    }

    /**
     * Persists a newly created order.
     */
    @Override
    public void create(Order order) {
        OrderEntity entity = OrderEntityConvert.toEntity(order);
        OrderEntity saved = orderRepository.save(entity);
        Long savedOrderId = saved.getId();

        order.setId(savedOrderId);

        saved.getItemList().forEach(item -> order.getItemList().stream()
                .filter(domainItem -> domainItem.getSku().equals(item.getSku()))
                .findFirst()
                .ifPresent(domainItem -> {
                    domainItem.setId(item.getId());
                    domainItem.setOrderId(savedOrderId);
                }));

        if (savedOrderId == null) {
            throw new BusinessException("Create order failed");
        }
    }

    /**
     * Updates an existing order.
     */
    @Override
    public void update(Order order) {
        order.setUpdateTime(LocalDateTime.now());
        OrderEntity entity = orderRepository.findById(order.getId()).orElse(null);
        if (entity == null) {
            throw new BusinessException("Update order failed");
        }

        OrderEntityConvert.copyToEntity(order, entity);
        orderRepository.save(entity);
    }
}
