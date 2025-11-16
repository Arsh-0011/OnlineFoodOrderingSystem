package factory;

import payment.CashPayment;
import payment.CreditCardPayment;
import payment.PayPalPayment;
import payment.PaymentMethod;

// This one is trickier! Different payment methods need different parameters
// Hint: You might need multiple factory methods or use varargs

public class PaymentFactory {
    public static PaymentMethod createCreditCardPayment(String cardNumber,String cvv){
        if(cardNumber==null || cvv==null ) throw new NullPointerException("Card Number and CVV cannot be null");
        return new CreditCardPayment(cardNumber, cvv);
    }

    public static PaymentMethod createPayPalPayment(String email){
        if(email==null) throw new NullPointerException("Email cannot be null");
        return new PayPalPayment(email);
    }

    public static PaymentMethod createCashPayment(){
        return new CashPayment();
    }
}