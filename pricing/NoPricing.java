package pricing;

public class NoPricing implements PricingStrategy{
    @Override
    public double calculateFinalPrice(double basePrice){
        return basePrice;
    }
    
    @Override
    public String getDiscountDescription(){
        return "No discount applied";
    }
}
