package payment;

public class CashPayment implements PaymentMethod{
    
    public CashPayment(){
       
    }
    
    @Override
    public boolean processPayment(double amount){
        System.out.println("Cash payment of $"+amount+" will be collected on delivery");
        return true;
    }
    @Override
    public String getPaymentType(){
        return "Cash";
    }

}
