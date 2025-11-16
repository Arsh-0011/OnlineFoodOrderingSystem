package pricing;

public class FirstOrderDiscount implements PricingStrategy{

    private double discountPercentage;

    public FirstOrderDiscount(double percentage){
        this.discountPercentage=percentage;
    }

    @Override
    public double calculateFinalPrice(double basePrice){
        return basePrice - (discountPercentage/100)*basePrice;
    }
    
    @Override
    public String getDiscountDescription(){
        return "First order discount:"+this.discountPercentage+"% off";
    }
}
