package service;

import model.Order;
import config.AppConfig;

public class OrderService {
    
    public double calculateTotal(Order order) {
        AppConfig config=AppConfig.getInstance();
        double tax=Double.parseDouble(config.getConfig("tax.rate"));
        Double totalWithoutTax= order.getPricingStrategy().calculateFinalPrice(order.getItemsTotal())+ order.getRestaurant().getDeliveryFee();

        return totalWithoutTax + totalWithoutTax*tax;
    }
    
    public void processOrder(Order order) {

        System.out.println("-----------Order Details---------------");
        order.getRestaurant().displayInfo();
        
        double itemsTotal=order.getItemsTotal();
        double discountApplied=(order.getItemsTotal()-order.getPricingStrategy().calculateFinalPrice(order.getItemsTotal()));
        double deliveryFee=order.getRestaurant().getDeliveryFee();
        double tax=Double.parseDouble(AppConfig.getInstance().getConfig("tax.rate"));
        double finalTotal=this.calculateTotal(order);
        
        System.out.println("Items Total: "+itemsTotal);
        System.out.println("Discount Applied: "+discountApplied);
        System.out.println("Delivery Fee: "+ deliveryFee);
        System.out.println("Tax: "+tax+"%");
        System.out.println("Final Total: "+finalTotal);
        System.out.println("------------------------------------");

        boolean success=order.getPaymentMethod().processPayment(this.calculateTotal(order));
        if(success){
            System.out.println("Order Processed");
        }
        else{
            System.out.println("Payment Failed");
        }
    }
}
