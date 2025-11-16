package pricing;

public interface PricingStrategy {
    double calculateFinalPrice(double basePrice);
    String getDiscountDescription();
}