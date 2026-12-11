import java.util.Scanner;

public class BankingProblem {
    static double balance = 0;
    public static void main(){
        //this program handles basic banking functions like deposit, withdraw, display,
        //using methods.
        Scanner scanner = new Scanner(System.in);


        double amount;
        boolean isRunning = true;
        int choice = 0;

        while(isRunning) {

            System.out.println("Enter your choice");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance();
                case 2 -> {
                    System.out.print("Enter amount to be deposited: ");
                    amount = scanner.nextDouble();
                    deposit(amount);
                }
                case 3 -> {
                    System.out.print("Enter the amount to be withdrawn: ");
                    amount = scanner.nextDouble();
                    withdraw(amount);
                }
                case 4 -> {
                    isRunning = false;
                }
                default -> System.out.println("Enter a valid choice");
            }
        }


        scanner.close();
    }

    private static void withdraw(double amount) {
        if(amount > balance){
            System.out.println("You don't have enough money.");
            return;
        } else if (amount < 0) {
            System.out.println("You cannot withdraw negative amount of money.");

        }
        else {
            balance -= amount;
        }
    }

    private static void showBalance() {
        System.out.printf("You have %.2f Rs.\n", balance);
    }

    private static void deposit(double amount) {
        if(amount <= 0) {
            System.out.println("You must deposit an amount greater than 0.");
            return;
        }
        balance += amount;
        System.out.printf("You deposited %f Rs.\n", amount);
    }
}
