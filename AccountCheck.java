// User-defined exception class
class MyException extends Exception {
    public MyException(String message) {
        super(message);
    }
}

public class AccountCheck {
    public static void main(String[] args) {
        // Arrays for account details
        int accNo[] = {101, 102, 103, 104};
        String custName[] = {"Kaushik", "Arjun", "Riya", "Suman"};
        double balance[] = {5000, 800, 1200, 600};

        double minBalance = 1000; // minimum required balance

        for (int i = 0; i < accNo.length; i++) {
            try {
                if (balance[i] < minBalance) {
                    // Raise exception if balance is less
                    throw new MyException("Balance amount less");
                } else {
                    System.out.println("Account No: " + accNo[i] +
                                       ", Name: " + custName[i] +
                                       ", Balance: " + balance[i]);
                }
            } catch (MyException e) {
                System.out.println("Account No: " + accNo[i] +
                                   ", Name: " + custName[i] +
                                   ", Balance: " + balance[i]);
                System.out.println("Exception: " + e.getMessage());
            }
        }
    }
}

