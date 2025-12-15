
import java.util.Scanner;

class Mechine {

    // Initial balance set to 0.0f within the class definition
    float Balance = 0.0f;
    int PIN = 5674;
    // Keep the scanner open and shared across methods to prevent resource leaks and repeated object creation
    private Scanner sc = new Scanner(System.in);

    public void checkpin() {
        System.out.println("Enter Your PIN: ");
        // Ensure input is handled correctly
        if (sc.hasNextInt()) {
            int enterPin = sc.nextInt();
            if (enterPin == PIN) {
                menu();
            } else {
                System.out.println("Enter a valid PIN");
                // Optional: give another chance to enter PIN or exit
                checkpin();
            }
        } else {
            System.out.println("Invalid input. Please enter a number.");
            // Clear the invalid input from the scanner buffer
            sc.next();
            checkpin();
        }
    }

    // All methods must be inside the class body
    public void menu() {
        System.out.println("\nEnter Your Choice: ");
        System.out.println("1. Check A/C Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. EXIT");

        if (sc.hasNextInt()) {
            int opt = sc.nextInt();
            switch (opt) {
                case 1:
                    CheckBalance();
                    break;
                case 2:
                    withdraw();
                    break;
                case 3:
                    depositMoney();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    // Close scanner when exiting the application
                    sc.close();
                    return;
                default:
                    System.out.println("Enter valid choice");
                    menu(); // Ask again
                    break;
            }
        } else {
            System.out.println("Invalid input. Please enter a number (1-4).");
            sc.next(); // Clear invalid input
            menu(); // Ask again
        }
    }

    public void CheckBalance() {
        System.out.println("Balance : " + Balance);
        menu(); // Return to main menu
    }

    public void withdraw() {
        System.out.println("Enter amount to withdraw: ");
        if (sc.hasNextFloat()) {
            float amount = sc.nextFloat();
            if (amount > Balance || amount <= 0) {
                // Changed System.err.println to standard output for consistency
                System.out.println("Insufficient Balance or Invalid Amount.");
            } else {
                Balance = Balance - amount;
                System.out.println("Money Withdrawn Successfully: ");
            }
        } else {
            System.out.println("Invalid amount input.");
            sc.next(); // Clear invalid input
        }
        menu(); // Return to main menu
    }

    public void depositMoney() {
        System.out.println("Enter the Amount: ");
        if (sc.hasNextFloat()) {
            float amount = sc.nextFloat();
            if (amount <= 0) {
                System.out.println("Amount must be positive.");
            } else {
                Balance = Balance + amount;
                System.out.println("Money Deposited Successfully. New Balance: " + Balance);
            }
        } else {
            System.out.println("Invalid amount input.");
            sc.next(); // Clear invalid input
        }
        menu(); // Return to main menu (this was missing in original code)
    }
}

// Renamed the main class to 'ATMmachine' (or whatever you save the file as)
public class Atmmechine {

    public static void main(String[] args) {
        Mechine obj = new Mechine();
        // You can set initial balance here, or let the class default to 0.0f
        obj.Balance = 5000.00f; // Use 'f' suffix for float literal
        obj.checkpin();
    }
}
