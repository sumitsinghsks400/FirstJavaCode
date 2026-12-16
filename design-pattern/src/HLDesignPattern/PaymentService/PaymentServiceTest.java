package HLDesignPattern.PaymentService;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentServiceTest {

    @Test
    void shouldPayUsingCreditCard() {

        PaymentService service =
                new PaymentService(new CreditCardPayment());

        String result = service.makePayment(1000);

        assertEquals(
                "Paid ₹1000.0 using Credit Card",
                result);
    }

    @Test
    void shouldPayUsingUpi() {

        PaymentService service =
                new PaymentService(new UpiPayment());

        String result = service.makePayment(500);

        assertEquals(
                "Paid ₹500.0 using UPI",
                result);
    }

    @Test
    void shouldPayUsingPaypal() {

        PaymentService service =
                new PaymentService(new PaypalPayment());

        String result = service.makePayment(750);

        assertEquals(
                "Paid ₹750.0 using PayPal",
                result);
    }

    @Test
    void shouldChangePaymentStrategy() {

        PaymentService service =
                new PaymentService(new CreditCardPayment());

        service.setPaymentStrategy(new UpiPayment());

        String result = service.makePayment(300);

        assertEquals(
                "Paid ₹300.0 using UPI",
                result);
    }

    @Test
    void shouldThrowExceptionForInvalidAmount() {

        PaymentService service =
                new PaymentService(new CreditCardPayment());

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> service.makePayment(0));

        assertEquals(
                "Amount must be greater than zero",
                exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForNegativeAmount() {

        PaymentService service =
                new PaymentService(new PaypalPayment());

        assertThrows(
                IllegalArgumentException.class,
                () -> service.makePayment(-500));
    }
}