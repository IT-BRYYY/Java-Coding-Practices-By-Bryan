
package OOP;

import java.util.ArrayList;

interface WebhookDeliverable {
    boolean deliver();
    void retry();
}

abstract class WebhookEvent implements WebhookDeliverable {
    private String eventId;
    private String eventType;
    private int attempts;
    private String status;

    public WebhookEvent(String eventId, String eventType) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.attempts = 0;
        this.status = "PENDING";
    }

    public String getEventId() {
        return eventId;
    }

    public String getEventType() {
        return eventType;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getStatus() {
        return status;
    }

    protected void increaseAttempts() {
        attempts++;
    }

    protected void updateStatus(String status) {
        this.status = status;
    }

    public abstract String getPayload();
}

class PaymentWebhook extends WebhookEvent {
    private double amount;

    public PaymentWebhook(String eventId, double amount) {
        super(eventId, "PAYMENT_COMPLETED");
        this.amount = amount;
    }

    @Override
    public String getPayload() {
        return "Payment amount: PHP " + amount;
    }

    @Override
    public boolean deliver() {
        increaseAttempts();

        // Simulated receiving application response
        if (getAttempts() >= 2) {
            updateStatus("DELIVERED");
            return true;
        }

        updateStatus("FAILED");
        return false;
    }

    @Override
    public void retry() {
        if (getStatus().equals("DELIVERED")) {
            System.out.println("Event already delivered.");
            return;
        }

        System.out.println("Retrying event: " + getEventId());

        if (deliver()) {
            System.out.println("Delivery successful!");
        } else {
            System.out.println("Delivery failed. Try again later.");
        }
    }
}

public class WebhookDeliveryDemo {
    public static void main(String[] args) {

        ArrayList<WebhookEvent> events = new ArrayList<>();

        events.add(new PaymentWebhook("EVT-001", 2500.00));
        events.add(new PaymentWebhook("EVT-002", 1500.00));

        for (WebhookEvent event : events) {
            System.out.println("\nEvent ID: " + event.getEventId());
            System.out.println("Type: " + event.getEventType());
            System.out.println("Payload: " + event.getPayload());

            boolean successful = event.deliver();

            System.out.println("First delivery: "
                    + (successful ? "SUCCESS" : "FAILED"));

            if (!successful) {
                event.retry();
            }

            System.out.println("Attempts: " + event.getAttempts());
            System.out.println("Final status: " + event.getStatus());
        }
    }
}
