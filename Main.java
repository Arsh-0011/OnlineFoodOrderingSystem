import model.Order;
import service.OrderService;
import factory.*;
import restaurant.Restaurant;
import payment.PaymentMethod;
import pricing.PricingStrategy;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== FOOD ORDERING SYSTEM =====\n");
        
        OrderService orderService = new OrderService();
        
        // Scenario 1: Fast food order with first-time discount, pay by credit card
        Order order1=new Order(RestaurantFactory.createRestaurant("FASTFOOD", "Fast Food Corner"), 100);
        order1.setPricingStrategy(PricingStrategyFactory.createFirstOrderPricingStrategy(10));
        order1.setPaymentMethod(PaymentFactory.createCashPayment());

        orderService.processOrder(order1);
        
        // Scenario 2: Fine dining order with loyalty discount, pay by PayPal
        Order order2=new Order(RestaurantFactory.createRestaurant("FINEDINING", "Fine Dining Restaurant"),120);
        order2.setPricingStrategy(PricingStrategyFactory.createLoyaltyPricingStrategy(2));
        order2.setPaymentMethod(PaymentFactory.createPayPalPayment("arsh@gmail.com"));

        orderService.processOrder(order2);
        
        // Scenario 3: Cafe order with seasonal discount, pay by cash
        Order order3=new Order(RestaurantFactory.createRestaurant("CAFE", "Starbucks"),70);
        order3.setPricingStrategy(PricingStrategyFactory.createSeasonalDiscountPricingStrategy("Summers", 10));
        order3.setPaymentMethod(PaymentFactory.createCashPayment());

        orderService.processOrder(order3);
    }
}