package ExerciseNoAiGuide;

abstract class Hero {
    private String name;

    protected Hero(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public abstract int attack();
}

class Warrior extends Hero {

    Warrior(String name){
        super(name);
    }

    @Override
    public int attack(){
        return 30;
    }
}

class Mage extends Hero {

    Mage(String name){
        super(name);
    }

    @Override
    public int attack(){
        return 45;
    }
}

class Archer extends Hero{
    Archer(String name){
        super(name);
    }

    @Override
    public int attack(){
        return 20;
    }
}


public class HeroBattle {
    public static void main (String[]args){
        int monsterHp = 100;
        int damage;
        int rounds = 0;

        Hero [] names = {
                new Warrior("Ana"),
                new Mage("Ben"),
                new Archer("Carl")
        };

        while(monsterHp > 0) {
            rounds ++;
            for (Hero h : names) {

                damage = h.attack();
                monsterHp = Math.max(0, monsterHp - damage);

                System.out.println(h.getName() + " attacks for "
                            + damage + ". Monster health: " + monsterHp);


                if(monsterHp == 0){
                    System.out.println("Monster Defeated in " + rounds + " rounds!");
                    break;
                }
            }
        }
    }
}