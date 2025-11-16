package payment;

public class CreditCardPayment implements PaymentMethod{
    @SuppressWarnings("unused")
    private String cardNumber;
    @SuppressWarnings("unused")
    private String cvv;

    public CreditCardPayment(String cardNumber,String cvv){
        this.cardNumber=cardNumber;
        this.cvv=cvv;
    }
    
    @Override
    public boolean processPayment(double amount){
        System.out.println("Processing credit card payment of $"+amount);
        return true;
    }
    @Override
    public String getPaymentType(){
        return "Credit Card";
    }

}
