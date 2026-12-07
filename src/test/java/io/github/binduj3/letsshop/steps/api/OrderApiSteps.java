package io.github.binduj3.letsshop.steps.api;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.binduj3.letsshop.api.OrderApi;
import io.github.binduj3.letsshop.api.ProductApi;
import io.github.binduj3.letsshop.api.models.CreateOrderResponse;
import io.github.binduj3.letsshop.api.models.DeleteOrderResponse;
import io.github.binduj3.letsshop.api.models.OrderItem;
import io.github.binduj3.letsshop.context.TestContext;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderApiSteps {

    private final TestContext context;

    public OrderApiSteps(TestContext context) {
        this.context = context;
    }

    @When("the user creates an order for {string} to {string} through the API")
    public void theUserCreatesAnOrderForToThroughTheAPI(String productName, String country) {
        String productId = ProductApi.getProductId(context.getToken(), productName);
        CreateOrderResponse response = OrderApi.createOrder(context.getToken(), List.of(new OrderItem(country, productId)));

        List<String> orderIds = response.orders();
        context.addOrderIds(orderIds);
    }

    @Then("an order ID is returned")
    public void anOrderIDIsReturned() {
        assertEquals(1, context.getOrderIds().size(), "order count is incorrect");
    }

    @When("the user deletes the order through the API")
    public void theUserDeletesTheOrderThroughTheAPI() {
        List<String> orderIds = context.getOrderIds();
        DeleteOrderResponse response = OrderApi.deleteOrder(context.getToken(), orderIds.getFirst());
        context.setDeleteMessage(response.message());
    }

    @Then("the order is deleted")
    public void theOrderIsDeleted() {
        String message = context.getDeleteMessage();
        assertEquals("Orders Deleted Successfully", message, "Message is incorrect");
    }
}
