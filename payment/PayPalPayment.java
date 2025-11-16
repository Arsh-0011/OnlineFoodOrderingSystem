package payment;

public class PayPalPayment implements PaymentMethod{
    private String email;

    public PayPalPayment(String email){
       this.email=email;
    }
    
    @Override
    public boolean processPayment(double amount){
        System.out.println("Processing PayPal payment of $"+amount+" for "+this.email);
        return true;
    }
    @Override
    public String getPaymentType(){
        return "PayPal";
    }

}
