package io.github.binduj3.letsshop.api.models;

import java.util.List;

public record CreateOrderRequest(List<OrderItem> orders) {
}
