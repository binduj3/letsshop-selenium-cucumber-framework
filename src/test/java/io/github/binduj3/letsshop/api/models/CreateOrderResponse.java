package io.github.binduj3.letsshop.api.models;

import java.util.List;

public record CreateOrderResponse(List<String>orders ,List<String> productOrderId ,String message) {
}
