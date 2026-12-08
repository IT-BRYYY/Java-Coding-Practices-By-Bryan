package OOP;

abstract class InventoryItem {
    private String productName;
    private int stock;
    private int reservedStock;

    public InventoryItem(String productName, int stock) {
        this.productName = productName;
        this.stock = stock;
        this.reservedStock = 0;
    }

    public String getProductName() {
        return productName;
    }

    public int getStock() {
        return stock;
    }

    public int getReservedStock() {
        return reservedStock;
    }

    public int getAvailableStock() {
        return stock - reservedStock;
    }

    protected void updateReservedStock(int quantity) {
        reservedStock += quantity;
    }

    public abstract int getMaximumReservation();

    public abstract String getCategory();

    public void displayInfo() {
        System.out.println("Product: " + productName);
        System.out.println("Category: " + getCategory());
        System.out.println("Total Stock: " + stock);
        System.out.println("Reserved Stock: " + reservedStock);
        System.out.println("Available Stock: " + getAvailableStock());
    }
}

interface Reservable {
    boolean reserve(int quantity);

    boolean release(int quantity);

    void reserveItem();
}

class ElectronicItem extends InventoryItem implements Reservable {

    public ElectronicItem(String productName, int stock) {
        super(productName, stock);
    }

    @Override
    public int getMaximumReservation() {
        return 2;
    }

    @Override
    public String getCategory() {
        return "Electronics";
    }

    @Override
    public boolean reserve(int quantity) {
        if (quantity <= 0
                || quantity > getMaximumReservation()
                || quantity > getAvailableStock()) {
            return false;
        }

        updateReservedStock(quantity);
        return true;
    }

    @Override
    public boolean release(int quantity) {
        if (quantity <= 0 || quantity > getReservedStock()) {
            return false;
        }

        updateReservedStock(-quantity);
        return true;
    }

    @Override
    public void reserveItem() {

    }
}

class ClothingItem extends InventoryItem implements Reservable {

    public ClothingItem(String productName, int stock) {
        super(productName, stock);
    }

    @Override
    public int getMaximumReservation() {
        return 5;
    }

    @Override
    public String getCategory() {
        return "Clothing";
    }

    @Override
    public boolean reserve(int quantity) {
        if (quantity <= 0
                || quantity > getMaximumReservation()
                || quantity > getAvailableStock()) {
            return false;
        }

        updateReservedStock(quantity);
        return true;
    }

    @Override
    public boolean release(int quantity) {
        if (quantity <= 0 || quantity > getReservedStock()) {
            return false;
        }

        updateReservedStock(-quantity);
        return true;
    }

    @Override
    public void reserveItem() {

    }
}

public class InventoryReservationDemo {
    public static void main(String[] args) {

        InventoryItem[] products = {
                new ElectronicItem("Laptop", 10),
                new ClothingItem("T-Shirt", 20)
        };

        Reservable[] reservations = {
                (Reservable) products[0],
                (Reservable) products[1]
        };

        int[] requestedQuantities = {2, 4};

        for (int i = 0; i < products.length; i++) {

            InventoryItem product = products[i];

            product.displayInfo();

            boolean successful = reservations[i]
                    .reserve(requestedQuantities[i]);

            System.out.println("Reservation Successful: "
                    + successful);

            System.out.println("After Reservation:");
            product.displayInfo();

            System.out.println();
        }

        System.out.println("Releasing 1 laptop reservation...");

        reservations[0].release(1);

        products[0].displayInfo();
    }
}