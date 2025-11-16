package factory;

import restaurant.CafeRestaurant;
import restaurant.FastFoodRestaurant;
import restaurant.FineDiningRestaurant;
import restaurant.Restaurant;

public class RestaurantFactory {
    public static Restaurant createRestaurant(String type,String name){
        if(type==null || name==null){
            throw new NullPointerException("Type or Name cannot be null");
        }
        switch(type){
            case "FASTFOOD":
                return new FastFoodRestaurant(name);
            case "FINEDINING":
                return new FineDiningRestaurant(name);
            case "CAFE":
                return new CafeRestaurant(name);
            default:
                throw new IllegalArgumentException("Not a valid type");
        }
    }
}
