
package OOP;

import java.util.ArrayList;
import java.util.List;

enum InspectionStatus {
    PENDING,
    PASSED,
    FAILED
}

interface QualityInspectable {
    boolean performInspection();
}

abstract class ManufacturedProduct {

    private String serialNumber;
    private String productName;
    private InspectionStatus status;

    public ManufacturedProduct(String serialNumber, String productName) {

        if (serialNumber == null || serialNumber.isBlank()
                || productName == null || productName.isBlank()) {
            throw new IllegalArgumentException(
                    "Product information cannot be empty."
            );
        }

        this.serialNumber = serialNumber;
        this.productName = productName;
        this.status = InspectionStatus.PENDING;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public String getProductName() {
        return productName;
    }

    public InspectionStatus getStatus() {
        return status;
    }

    public void updateStatus(InspectionStatus status) {
        this.status = status;
    }

    public abstract String getProductType();

    public abstract boolean performInspection();

    public void displayInformation() {
        System.out.println("Serial Number: " + serialNumber);
        System.out.println("Product: " + productName);
        System.out.println("Type: " + getProductType());
        System.out.println("Inspection Status: " + status);
    }
}

class Smartphone extends ManufacturedProduct
        implements QualityInspectable {

    private boolean screenPassed;
    private boolean batteryPassed;

    public Smartphone(
            String serial,
            String name,
            boolean screenPassed,
            boolean batteryPassed
    ) {
        super(serial, name);
        this.screenPassed = screenPassed;
        this.batteryPassed = batteryPassed;
    }

    @Override
    public String getProductType() {
        return "Smartphone";
    }

    @Override
    public boolean performInspection() {

        boolean passed = screenPassed && batteryPassed;

        updateStatus(
                passed ? InspectionStatus.PASSED
                        : InspectionStatus.FAILED
        );

        return passed;
    }
}

class Laptop extends ManufacturedProduct
        implements QualityInspectable {

    private boolean keyboardPassed;
    private boolean hardwarePassed;

    public Laptop(
            String serial,
            String name,
            boolean keyboardPassed,
            boolean hardwarePassed
    ) {
        super(serial, name);
        this.keyboardPassed = keyboardPassed;
        this.hardwarePassed = hardwarePassed;
    }

    @Override
    public String getProductType() {
        return "Laptop";
    }

    @Override
    public boolean performInspection() {

        boolean passed = keyboardPassed && hardwarePassed;

        updateStatus(
                passed ? InspectionStatus.PASSED
                        : InspectionStatus.FAILED
        );

        return passed;
    }
}

class QualityControlCenter {

    private List<ManufacturedProduct> products =
            new ArrayList<>();

    public void registerProduct(ManufacturedProduct product) {

        if (product == null) {
            throw new IllegalArgumentException(
                    "Product cannot be null."
            );
        }

        for (ManufacturedProduct existing : products) {

            if (existing.getSerialNumber()
                    .equals(product.getSerialNumber())) {

                throw new IllegalArgumentException(
                        "Serial number already registered."
                );
            }
        }

        products.add(product);

        System.out.println(
                product.getProductName() + " registered."
        );
    }

    public void inspectAllProducts() {

        System.out.println("\n===== QUALITY INSPECTION =====");

        for (ManufacturedProduct product : products) {

            boolean passed = product.performInspection();

            System.out.println(
                    product.getProductName() + ": "
                            + (passed ? "PASSED" : "FAILED")
            );
        }
    }

    public void approveForShipment() {

        System.out.println("\n===== SHIPMENT APPROVAL =====");

        for (ManufacturedProduct product : products) {

            if (product.getStatus() == InspectionStatus.PASSED) {

                System.out.println(
                        product.getProductName()
                                + " approved for shipment."
                );

            } else {

                System.out.println(
                        product.getProductName()
                                + " cannot be shipped."
                );
            }
        }
    }

    public void displayProducts() {

        System.out.println("\n===== PRODUCT RECORDS =====");

        for (ManufacturedProduct product : products) {
            product.displayInformation();
            System.out.println("--------------------");
        }
    }
}

public class QualityControlDemo {

    public static void main(String[] args) {

        QualityControlCenter center = new QualityControlCenter();

        center.registerProduct(
                new Smartphone("SP001", "Galaxy Phone", true, true)
        );

        center.registerProduct(
                new Laptop("LP001", "Business Laptop", true, false)
        );

        center.registerProduct(
                new Smartphone("SP002", "Budget Phone", false, true)
        );

        center.inspectAllProducts();

        center.approveForShipment();

        center.displayProducts();
    }
}
