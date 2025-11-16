package model;

import restaurant.Restaurant;
import payment.PaymentMethod;
import pricing.PricingStrategy;

public class Order {
    private Restaurant restaurant;
    private double itemsTotal;
    private PaymentMethod paymentMethod;
    private PricingStrategy pricingStrategy;
    
    public Order(Restaurant restaurant, double itemsTotal) {
        this.restaurant = restaurant;
        this.itemsTotal = itemsTotal;
    }
    
    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }
    
    public Restaurant getRestaurant() {
        return restaurant;
    }
    
    public double getItemsTotal() {
        return itemsTotal;
    }
    
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }
    
    public PricingStrategy getPricingStrategy() {
        return pricingStrategy;
    }
}