package pricing;

public class LoyaltyDiscount implements PricingStrategy{

    private int tier;
    private int multiplier=5;
    public LoyaltyDiscount(int tierLevel){
        this.tier=tierLevel;
    }

    @Override
    public double calculateFinalPrice(double basePrice){
        return basePrice - ((double)multiplier*tier/100)*basePrice;
    }
    
    @Override
    public String getDiscountDescription(){
        return "Loyalty discount:(Tier "+this.tier+"):"+(multiplier*tier)+"% off";
    }
}
