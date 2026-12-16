package HLDesignPattern.Notification;

public class Main {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.subscribe(new EmailObserver());
        service.subscribe(new SmsObserver());
        service.subscribe(new PushObserver());

        service.notifyUsers("Order Placed");
    }
}