package ExerciseNoAiGuide;

interface Chargeable {
    String charge();
}

interface Ringable {
    String ring();
}

class Phone implements Chargeable, Ringable {
    @Override
     public String charge() {
        return "Phone is charging with USB-C";
    }

    @Override
    public String ring(){
        return "Phone says Ring ring";
    }
}

class Laptop implements Chargeable {
    @Override
    public String charge(){
        return "Laptop is charging with a power adapter";
    }
}

class Chair {

}

class DoorBell implements Ringable{
    @Override
    public String ring(){
        return "Doorbell says Ding dong";
    }
}

public class ChargePractice {
    public static void main (String[]args){
        Object [] things = {
                new Phone(),
                new Chair(),
                new Laptop(),
                new DoorBell()
        };

        for(Object thing : things){
            if(thing instanceof Chargeable){
                Chargeable cha = (Chargeable) thing;
                System.out.println(cha.charge());
            }if(thing instanceof Ringable){
                Ringable sha = (Ringable) thing;
                System.out.println(sha.ring());
            }if(!(thing instanceof Chargeable) && !(thing instanceof Ringable)){
                System.out.println(thing.getClass().getSimpleName() + " cannot do nothing");
            }
        }
    }
}
