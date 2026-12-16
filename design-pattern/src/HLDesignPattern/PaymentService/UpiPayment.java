package HLDesignPattern.PaymentService;

public class UpiPayment implements PaymentStrategy {

    @Override
    public String pay(double amount) {
        return "Paid ₹" + amount + " using UPI";
    }
}
