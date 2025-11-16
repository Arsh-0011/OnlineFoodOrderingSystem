FoodOrderingSystem/
├── config/
│   └── AppConfig.java (Singleton)
├── model/
│   ├── Order.java
│   └── Restaurant.java
├── restaurant/
│   ├── Restaurant.java (interface)
│   ├── FastFoodRestaurant.java
│   ├── FineDiningRestaurant.java
│   └── CafeRestaurant.java
├── factory/
│   ├── RestaurantFactory.java
│   └── PaymentFactory.java
├── payment/
│   ├── PaymentMethod.java (interface)
│   ├── CreditCardPayment.java
│   ├── PayPalPayment.java
│   └── CashPayment.java
├── pricing/
│   ├── PricingStrategy.java (interface)
│   ├── NoPricing.java
│   ├── FirstOrderDiscount.java
│   ├── LoyaltyDiscount.java
│   └── SeasonalDiscount.java
├── service/
│   └── OrderService.java
└── Main.java