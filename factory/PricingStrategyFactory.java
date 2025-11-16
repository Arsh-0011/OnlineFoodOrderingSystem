package factory;

import pricing.FirstOrderDiscount;
import pricing.LoyaltyDiscount;
import pricing.NoPricing;
import pricing.PricingStrategy;
import pricing.SeasonalDiscount;

public class PricingStrategyFactory {

    public static PricingStrategy createNoDiscountPricingStrategy(){
        return new NoPricing();
    }

    public static PricingStrategy createFirstOrderPricingStrategy(double percentage){
        return new FirstOrderDiscount(percentage);
    }
    
    public static PricingStrategy createLoyaltyPricingStrategy(int tierLevel){
        if(tierLevel<1 || tierLevel>3) throw new IllegalArgumentException("Enter a valid value for tierLevel");
        return new LoyaltyDiscount(tierLevel);
    }
    public static PricingStrategy createSeasonalDiscountPricingStrategy(String season,double discount){
        if(season==null) throw new NullPointerException("Season cannot be null");
        return new SeasonalDiscount(season, discount);
    }

}