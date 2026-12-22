package ExerciseNoAiGuide;

abstract class Product {
    private String productName;
    private double basePrice;

    protected Product(String productName, double basePrice){
        this.productName = productName;
        this.basePrice = basePrice;
    }

    public String getProductName(){
        return productName;
    }

    public double getBasePrice(){
        return basePrice;
    }


    public void setBasePrice(double basePrice){
        this.basePrice = basePrice;
    }

    public abstract double finalPrice();

}

class Food extends Product {
    Food(String productName, double basePrice){
        super(productName, basePrice);
    }

    @Override
    public double finalPrice(){
         return getBasePrice();
    }
}

class Electronics extends Product {

    private static final double tax = 0.12;

    Electronics(String productName, double basePrice){
        super(productName, basePrice);
    }

    @Override
    public double finalPrice(){
        double taxAmount = getBasePrice() * tax;
        return getBasePrice() + taxAmount;
    }
}

class Clothing extends Product {
    Clothing(String productName, double basePrice){
        super(productName, basePrice);
    }

    @Override
    public double finalPrice(){
        double discount = getBasePrice() * 0.20 ;
        return getBasePrice() - discount;
    }
}

class StoreCart {
    public static void main(String []args){
        Product [] products = {
                new Food("Bread",50),
                new Electronics("Phone", 10000),
                new Clothing("Shirt", 500)
        };

        for(Product p : products){
            double cartTotal = 0;
            System.out.println(p.getProductName() + ": " + p.finalPrice());

        }
    }
}