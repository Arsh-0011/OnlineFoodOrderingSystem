package restaurant;

public class FineDiningRestaurant implements Restaurant{
    private String name;
    private String type;
    private double deliveryFee;
    private int deliveryTime;

    public FineDiningRestaurant(String name){
        this.name=name;
        this.type="Fine Dining";
        this.deliveryFee=7.99;
        this.deliveryTime=45;
    }

    @Override
    public String getName(){
        return this.name;
    }
    public String getType(){
        return this.type;
    }
    public double getDeliveryFee(){
        return this.deliveryFee;
    }
    public int getEstimatedDeliveryTime(){
        return this.deliveryTime;
    } // in minutes
    public void displayInfo(){
        System.out.println("Name: "+this.name);
        System.out.println("type: "+this.type);
        System.out.println("deliveryFee: "+this.deliveryFee);
        System.out.println("deliveryTime: "+this.deliveryTime);
    }
}
