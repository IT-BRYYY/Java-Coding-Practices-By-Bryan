package ExerciseNoAiGuide;

public class PhonePractice implements Cloneable {
    private String model;
    private int battery;

    public PhonePractice(String model, int battery){
        this.model = model;
        this.battery = battery;
    }

    public PhonePractice clone(){
        try{
            return(PhonePractice) super.clone();
        }catch(CloneNotSupportedException e){
            throw new AssertionError();
        }
    }


    public static void main (String[]args){
        PhonePractice original =
                new PhonePractice("Nokia", 80);
        PhonePractice clone =
                original.clone();

        clone.battery = 20;
        clone.model = "Samsung";

        System.out.println("Original: " + original.model + " " + original.battery);
        System.out.println("Copy: " + clone.model + " " + clone.battery);
        System.out.println("Same object? " + (original == clone));



    }
}

