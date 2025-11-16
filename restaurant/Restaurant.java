package restaurant;

// Restaurant interface
public interface Restaurant {
    String getName();
    String getType();
    double getDeliveryFee();
    int getEstimatedDeliveryTime(); // in minutes
    void displayInfo();
}