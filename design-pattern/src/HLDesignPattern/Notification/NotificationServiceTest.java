package HLDesignPattern.Notification;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationServiceTest {

    @Test
    void shouldNotifySubscriber() {

        NotificationService service = new NotificationService();

        TestObserver observer = new TestObserver();

        service.subscribe(observer);

        service.notifyUsers("Payment Successful");

        assertEquals(
                "Payment Successful",
                observer.getReceivedMessage());
    }

    @Test
    void shouldSubscribeObservers() {

        NotificationService service = new NotificationService();

        service.subscribe(new TestObserver());
        service.subscribe(new TestObserver());

        assertEquals(2, service.subscriberCount());
    }

    @Test
    void shouldUnsubscribeObserver() {

        NotificationService service = new NotificationService();

        TestObserver observer = new TestObserver();

        service.subscribe(observer);
        service.unsubscribe(observer);

        assertEquals(0, service.subscriberCount());
    }

    @Test
    void shouldNotifyMultipleObservers() {

        NotificationService service = new NotificationService();

        TestObserver observer1 = new TestObserver();
        TestObserver observer2 = new TestObserver();

        service.subscribe(observer1);
        service.subscribe(observer2);

        service.notifyUsers("Gym Membership Renewed");

        assertEquals("Gym Membership Renewed",
                observer1.getReceivedMessage());

        assertEquals("Gym Membership Renewed",
                observer2.getReceivedMessage());
    }
}