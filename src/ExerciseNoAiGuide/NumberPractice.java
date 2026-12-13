package ExerciseNoAiGuide;
import java.util.ArrayList;

public class NumberPractice {
    public static void main (String []args) {
        ArrayList<Number> list = new ArrayList<>();

        int wholeNumber = 50;
        double decimalNumber = 3234.65;
        long longNumber = 99L;

        list.add(wholeNumber);
        list.add(decimalNumber);
        list.add(longNumber);

        System.out.println(list);
        System.out.println("Total: " + getTotal(list));
        System.out.println("Largest: " + getLargest(list));


    }

    public static Number getLargest(ArrayList<Number> list){
        Number largest = list.get(0);
        for (Number n : list) {
            if(n.doubleValue() > largest.doubleValue()){
                largest = n;
            }
        }
        return largest;
    }

    public static double getTotal(ArrayList<Number> list) {
        double total = 0;

        for(Number n : list) {
            total += n.doubleValue();
        }
        return total;
    }
}
