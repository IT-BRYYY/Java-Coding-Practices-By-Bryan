package OOP;

abstract class PasswordPolicy {
    private String accountType;
    private int minimumLength;

    public PasswordPolicy(String accountType, int minimumLength) {
        this.accountType = accountType;
        this.minimumLength = minimumLength;
    }

    public String getAccountType() {
        return accountType;
    }

    public int getMinimumLength() {
        return minimumLength;
    }

    public boolean hasMinimumLength(String password) {
        return password.length() >= minimumLength;
    }

    public abstract boolean validatePassword(String password);

    public void displayInfo() {
        System.out.println("Account Type: " + accountType);
        System.out.println("Minimum Length: " + minimumLength);
    }
}

interface StrengthCheckable {
    boolean containsNumber(String password);

    boolean containsUppercase(String password);
}

class RegularPasswordPolicy extends PasswordPolicy {

    public RegularPasswordPolicy() {
        super("Regular Account", 8);
    }

    @Override
    public boolean validatePassword(String password) {
        return hasMinimumLength(password);
    }
}

class AdminPasswordPolicy extends PasswordPolicy
        implements StrengthCheckable {

    public AdminPasswordPolicy() {
        super("Administrator Account", 12);
    }

    @Override
    public boolean containsNumber(String password) {

        for (char character : password.toCharArray()) {
            if (Character.isDigit(character)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean containsUppercase(String password) {

        for (char character : password.toCharArray()) {
            if (Character.isUpperCase(character)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean validatePassword(String password) {
        return hasMinimumLength(password)
                && containsNumber(password)
                && containsUppercase(password);
    }
}

public class PasswordPolicyDemo {
    public static void main(String[] args) {

        PasswordPolicy[] policies = {
                new RegularPasswordPolicy(),
                new AdminPasswordPolicy()
        };

        String[] passwords = {
                "hello",
                "password123",
                "SecureAdmin123"
        };

        for (PasswordPolicy policy : policies) {

            policy.displayInfo();

            for (String password : passwords) {

                System.out.println("Password: " + password);

                System.out.println("Valid: "
                        + policy.validatePassword(password));
            }

            System.out.println();
        }
    }
}