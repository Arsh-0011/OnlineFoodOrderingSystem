package pricing;

public class SeasonalDiscount implements PricingStrategy{

    public String season;
    public double discount;
    public SeasonalDiscount(String season,double discount){
       this.season=season;
       this.discount=discount;
    }

    @Override
    public double calculateFinalPrice(double basePrice){
        return basePrice - ((double)discount/100)*basePrice;
    }
    
    @Override
    public String getDiscountDescription(){
        return "Seasonal discount:({"+this.season+"}):"+(discount)+"% off";
    }
}
