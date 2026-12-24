import java.util.Scanner;

class Expense {
    double income;
    String[] names = new String[100];
    double[] expenses = new double[100];
    int count = 0;

    Expense(double income) {
        this.income = income;
    }

    void addIncome(double amount) {
        income += amount;
        System.out.println("Income Added Successfully!");
    }

    void addExpense(String name, double amount) {
        if (count < 100) {
            names[count] = name;
            expenses[count] = amount;
            count++;
            System.out.println("Expense Added Successfully!");
        } else {
            System.out.println("Expense Limit Reached!");
        }
    }

    void display() {
        double total = 0;

        System.out.println("\n--- Expense Details ---");

        for (int i = 0; i < count; i++) {
            System.out.println(names[i] + " : " + expenses[i]);
            total += expenses[i];
        }

        System.out.println("Total Income: " + income);
        System.out.println("Total Expense: " + total);
        System.out.println("Remaining Balance: " + (income - total));
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Expense obj = new Expense(0);

        int choice = 0;

        while (choice != 4) {
            System.out.println("\n--- Expense Management ---");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Report");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Income: ");
                double amount = sc.nextDouble();
                obj.addIncome(amount);
            }
            else if (choice == 2) {
                sc.nextLine();

                System.out.print("Enter Expense Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Expense Amount: ");
                double amount = sc.nextDouble();

                obj.addExpense(name, amount);
            }
            else if (choice == 3) {
                obj.display();
            }
            else if (choice == 4) {
                System.out.println("Thank You!");
            }
            else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}