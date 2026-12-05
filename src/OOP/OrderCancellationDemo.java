package OOP;

abstract class PurchaseOrder {
    private String orderId;
    private double amount;
    private boolean cancelled;

    public PurchaseOrder(String orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
        this.cancelled = false;
    }

    public String getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    protected void markCancelled() {
        cancelled = true;
    }

    public abstract String getStatus();

    public abstract boolean canCancel();

    public void displayInfo() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Amount: " + amount);
        System.out.println("Status: " + getStatus());
        System.out.println("Can Cancel: " + canCancel());
    }
}

interface OrderCancellable {
    void cancelOrder();
}

class PendingPurchaseOrder extends PurchaseOrder
        implements OrderCancellable {

    public PendingPurchaseOrder(String orderId, double amount) {
        super(orderId, amount);
    }

    @Override
    public String getStatus() {
        if (isCancelled()) {
            return "CANCELLED";
        }

        return "PENDING";
    }

    @Override
    public boolean canCancel() {
        return !isCancelled();
    }

    @Override
    public void cancelOrder() {
        if (canCancel()) {
            markCancelled();
            System.out.println("Order cancelled successfully.");
        } else {
            System.out.println("Order is already cancelled.");
        }
    }
}

class ShippedPurchaseOrder extends PurchaseOrder {

    public ShippedPurchaseOrder(String orderId, double amount) {
        super(orderId, amount);
    }

    @Override
    public String getStatus() {
        return "SHIPPED";
    }

    @Override
    public boolean canCancel() {
        return false;
    }
}

public class OrderCancellationDemo {
    public static void main(String[] args) {

        PurchaseOrder[] orders = {
                new PendingPurchaseOrder("ORD-001", 1500),
                new ShippedPurchaseOrder("ORD-002", 2500),
                new PendingPurchaseOrder("ORD-003", 3500)
        };

        for (PurchaseOrder order : orders) {

            order.displayInfo();

            if (order instanceof OrderCancellable) {

                OrderCancellable cancellable =
                        (OrderCancellable) order;

                cancellable.cancelOrder();

                System.out.println("Updated Status: "
                        + order.getStatus());

            } else {
                System.out.println("This order cannot be cancelled.");
            }

            System.out.println();
        }
    }
}