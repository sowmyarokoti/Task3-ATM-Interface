package dailywork;

import java.util.Scanner;

// Bank Account Class
class BankAcc {
    double bal;

    BankAcc(double b) {
        bal = b;
    }

    void dep(double amt) {
        bal += amt;
        System.out.println("Amount deposited successfully.");
    }

    void wit(double amt) {
        if (amt <= bal) {
            bal -= amt;
            System.out.println("Please collect your cash.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    void chk() {
        System.out.println("Current Balance: " + bal);
    }
}

// ATM Class
public class task3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankAcc acc = new BankAcc(5000); // initial balance

        int ch;

        do {
            System.out.println("\n----- ATM MENU -----");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double d = sc.nextDouble();
                    if (d > 0) {
                        acc.dep(d);
                    } else {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double w = sc.nextDouble();
                    if (w > 0) {
                        acc.wit(w);
                    } else {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case 3:
                    acc.chk();
                    break;

                case 4:
                    System.out.println("Thank you for using ATM.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (ch != 4);

        sc.close();
    }
}
