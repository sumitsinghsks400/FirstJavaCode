package HLDesignPattern.Notification;

public class TestObserver implements Observer {

    private String receivedMessage;

    @Override
    public void update(String message) {
        receivedMessage = message;
    }

    public String getReceivedMessage() {
        return receivedMessage;
    }
}
