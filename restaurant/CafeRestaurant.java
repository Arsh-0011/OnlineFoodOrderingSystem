package restaurant;

public class CafeRestaurant implements Restaurant{
    private String name;
    private String type;
    private double deliveryFee;
    private int deliveryTime;

    public CafeRestaurant(String name){
        this.name=name;
        this.type="Cafe";
        this.deliveryFee=4.99;
        this.deliveryTime=30;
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
