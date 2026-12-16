package HLDesignPattern.PaymentService;

public class Main {

    public static void main(String[] args) {

        PaymentService paymentService =
                new PaymentService(new CreditCardPayment());

        System.out.println(paymentService.makePayment(2500));

        paymentService.setPaymentStrategy(new UpiPayment());

        System.out.println(paymentService.makePayment(1500));

        paymentService.setPaymentStrategy(new PaypalPayment());

        System.out.println(paymentService.makePayment(5000));
    }
}