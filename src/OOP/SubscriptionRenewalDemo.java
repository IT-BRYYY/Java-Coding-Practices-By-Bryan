
package OOP;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

interface AutoRenewable {
    void renew();
    void cancel();
}

abstract class Subscription implements AutoRenewable {

    private String subscriptionId;
    private String customerName;
    private LocalDate nextBillingDate;
    private boolean active;

    public Subscription(String subscriptionId, String customerName,
                        LocalDate nextBillingDate) {

        this.subscriptionId = subscriptionId;
        this.customerName = customerName;
        this.nextBillingDate = nextBillingDate;
        this.active = true;
    }

    public String getSubscriptionId() {
        return subscriptionId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getNextBillingDate() {
        return nextBillingDate;
    }

    public boolean isActive() {
        return active;
    }

    protected void updateBillingDate(LocalDate date) {
        nextBillingDate = date;
    }

    protected void deactivate() {
        active = false;
    }

    public abstract BigDecimal getRenewalAmount();

    public abstract void calculateNextBillingDate();

    @Override
    public void renew() {

        if (!active) {
            System.out.println("Subscription is inactive.");
            return;
        }

        System.out.println("Renewing subscription: " + subscriptionId);
        System.out.println("Renewal amount: PHP " + getRenewalAmount());

        calculateNextBillingDate();

        System.out.println("Next billing date: " + nextBillingDate);
    }

    @Override
    public void cancel() {

        if (!active) {
            System.out.println("Subscription is already inactive.");
            return;
        }

        deactivate();
        System.out.println("Subscription cancelled successfully.");
    }
}

class MonthlySubscription extends Subscription {

    private BigDecimal monthlyPrice;

    public MonthlySubscription(String id, String customer,
                               LocalDate billingDate,
                               BigDecimal monthlyPrice) {

        super(id, customer, billingDate);
        this.monthlyPrice = monthlyPrice;
    }

    @Override
    public BigDecimal getRenewalAmount() {
        return monthlyPrice;
    }

    @Override
    public void calculateNextBillingDate() {
        updateBillingDate(
                getNextBillingDate().plusMonths(1)
        );
    }
}

class AnnualSubscription extends Subscription {

    private BigDecimal annualPrice;

    public AnnualSubscription(String id, String customer,
                              LocalDate billingDate,
                              BigDecimal annualPrice) {

        super(id, customer, billingDate);
        this.annualPrice = annualPrice;
    }

    @Override
    public BigDecimal getRenewalAmount() {
        return annualPrice;
    }

    @Override
    public void calculateNextBillingDate() {
        updateBillingDate(
                getNextBillingDate().plusYears(1)
        );
    }
}

public class SubscriptionRenewalDemo {

    public static void main(String[] args) {

        Subscription monthly = new MonthlySubscription(
                "SUB-001",
                "Bryan",
                LocalDate.of(2026, 12, 14),
                new BigDecimal("499.00")
        );

        Subscription annual = new AnnualSubscription(
                "SUB-002",
                "Alex",
                LocalDate.of(2026, 12, 14),
                new BigDecimal("4999.00")
        );

        Subscription[] subscriptions = {monthly, annual};

        for (Subscription subscription : subscriptions) {

            System.out.println("\n-------------------------");
            System.out.println("Subscription ID: "
                    + subscription.getSubscriptionId());

            System.out.println("Customer: "
                    + subscription.getCustomerName());

            System.out.println("Current billing date: "
                    + subscription.getNextBillingDate());

            System.out.println("Active: "
                    + subscription.isActive());

            subscription.renew();
        }

        System.out.println("\n-------------------------");

        monthly.cancel();

        System.out.println("Monthly subscription active: "
                + monthly.isActive());

        monthly.renew();
    }
}
