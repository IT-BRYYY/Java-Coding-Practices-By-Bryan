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

            System.out.println(p.getProductName() + ": " + p.finalPrice());

        }
        System.out.println("Cart Total: " + getCartTotal(products));
        System.out.println("Most Expensive: " + getMostExpensive(products).getProductName());
        System.out.println("Items above 100.0: " + countAbove(products, 100));

    }
    public static double getCartTotal(Product[] products) {
        double total =  0;

        for(Product p : products){
            total += p.finalPrice();
        }
        return total;
    }

    public static Product getMostExpensive(Product[] products){
        Product best = products[0];

        for(Product p : products){
            if(p.finalPrice() > best.finalPrice()){
                 best = p;
            }
        }
        return best;
    }

    public static int countAbove(Product[] products, double limit){
        int count = 0;

        for(Product p : products){
            if(p.finalPrice() > limit){
                count++;
            }
        }
        return count;
    }
}