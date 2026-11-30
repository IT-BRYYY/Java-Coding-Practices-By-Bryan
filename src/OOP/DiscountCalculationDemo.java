package OOP;

import java.sql.SQLOutput;

abstract class CustomerMembership {
    private String customerName;
    private double purchaseAmount;

    public CustomerMembership (String customerName, double purchaseAmount){
        this.customerName = customerName;
        this.purchaseAmount = purchaseAmount;

    }

    public String getCustomerName(){
        return customerName;
    }

    public double getPurchaseAmount () {
        return purchaseAmount;
    }

    public abstract double calculateDiscount();

    public double calculateFinalPrice(){
        return purchaseAmount - calculateDiscount();
    }

    public void displayInfo() {
        System.out.println("Customer: " + customerName);
        System.out.println("Purchase: " + purchaseAmount);
        System.out.println("Discount: " + calculateDiscount());
        System.out.println("Final Price: " + calculateFinalPrice());
    }
}

interface RewardEarnable {
    int calculateRewardPoints();
}

class RegularMembership extends CustomerMembership {

    public RegularMembership (String customerName, double purchaseAmount){
        super(customerName, purchaseAmount);
    }

    @Override
    public double calculateDiscount() {
        return getPurchaseAmount() * 0.05;
    }
}

class PremiumMembership extends CustomerMembership implements RewardEarnable {
    public PremiumMembership(String customerName, double purchaseAmount){
        super(customerName, purchaseAmount);
    }

    @Override
    public double calculateDiscount(){
        return getPurchaseAmount();
    }

    @Override
    public int calculateRewardPoints () {
        return (int)(calculateFinalPrice() / 10);
    }
}

public class DiscountCalculationDemo {
    public static void main (String []args) {

        CustomerMembership[] customers = {
                new RegularMembership("Jhon", 1000),
                new PremiumMembership("Michael", 2000)
        };

        for(CustomerMembership customer : customers) {
            customer.displayInfo();

            if(customer instanceof RewardEarnable) {

                RewardEarnable reward = (RewardEarnable) customer;

                System.out.println("Reward Points: " + reward.calculateRewardPoints());
            }

            System.out.println();
        }
    }
}