package HLDesignPattern.Notification;

public class PushObserver implements Observer {

    @Override
    public void update(String message) {
        System.out.println("Push Notification sent : " + message);
    }
}
