package ExerciseNoAiGuide;

abstract class Account {
    private String owner;
    private double balance;

    protected Account(String owner, double balance){
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner(){
        return owner;
    }
    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        balance += amount;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }
    public abstract boolean withdraw(double amount);
}

class Savings extends Account{

    public Savings(String owner, double balance){
        super(owner,balance);
    }

    @Override
    public boolean withdraw(double amount){
        if(getBalance() >= amount){
            setBalance(getBalance() - amount);
            return true;
        }
        return false;

    }
}

class Checking extends Account{

    public Checking(String owner, double balance){
        super(owner, balance);

    }

    @Override
    public boolean withdraw(double amount){
        if(getBalance() + 500 >= amount){
            setBalance(getBalance() - amount);
            return true;
        }
        return false;
    }
}

class BankAccountDemo {
    public static void main(String[]args){

        Account [] accs  = {
                  new Savings("Ana", 1000),
                  new Checking("Ben", 200)
         };

        for(int round = 0; round < 2; round++){
            for(Account i : accs){
                boolean ok = i.withdraw(600);
                System.out.println(i.getOwner() + " withdraw 600.0: " +
                        (ok ? "success" : "failed") + ", balance " + i.getBalance());
            }
        }
    }
}