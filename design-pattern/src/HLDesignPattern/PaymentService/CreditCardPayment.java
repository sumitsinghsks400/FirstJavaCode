package HLDesignPattern.PaymentService;

public class CreditCardPayment implements PaymentStrategy {

    @Override
    public String pay(double amount) {
        return "Paid ₹" + amount + " using Credit Card";
    }
}
