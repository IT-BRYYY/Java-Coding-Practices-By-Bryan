package ExerciseNoAiGuide;
import java.util.ArrayList;

public class NumberStats {
    public static void main(String[]args){
        ArrayList<Number> list = new ArrayList<>();

        int wholeNumber = 10;
        int wholeNumber2 = 20;
        double doubleNumber = 2.5;
        long longNumber = 40L;
        double doubleNumber2 = 7.5;

        list.add(wholeNumber);
        list.add(doubleNumber);
        list.add(longNumber);
        list.add(doubleNumber2);
        list.add(wholeNumber2);

        System.out.println(list);
        System.out.println("Smallest: " + getSmallest(list));
        System.out.println("Average: " + getAverage(list));
        System.out.println("Count above: " + getCountAbove(list, 30));
    }

    public static Number getSmallest(ArrayList<Number>list){
        Number lowest = list.get(0);

        for(Number n : list){
            if(n.doubleValue() < lowest.doubleValue()){
                lowest = n;
            }
        }
        return lowest;
    }

    public static Number getAverage(ArrayList<Number>list){
        double total = 0;

        for(Number n : list){
            total += n.doubleValue();
        }
        return total / list.size();
    }

    public static Number getCountAbove(ArrayList<Number>list, double limit){
        int count = 0;

        for(Number n : list) {
            if(n.doubleValue() > limit){
                count++;
            }
        }
        return count;
    }
}
