package ExerciseNoAiGuide;

interface Flyable {
    String fly();
    default String land(){
        return "Landing safely";
    }
    static String rule(){
        return "All flyers must land";
    }
}

class Eagle implements Flyable{
    @Override
    public String fly(){
        return "Bird flaps its wings";
    }

}

class Plane implements Flyable {
    @Override
    public String fly() {
        return "Plane starts its engines";
    }

    @Override
    public String land(){
        return "Plane lands on the runway";
    }

}
class FlyPractice{
    public static void main(String[]args){
        Flyable [] flyers = {
                new Eagle(),
                new Plane()
        };

        System.out.println(Flyable.rule());
        for(Flyable f : flyers){
            System.out.println(f.fly());
            System.out.println(f.land());
        }
    }
}