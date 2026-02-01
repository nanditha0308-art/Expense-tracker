import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    String category;
    double amount;
    String date; // format: YYYY-MM-DD

    Expense(String category, double amount, String date) {
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    public String toString() {
        return date + " | " + category + " | $" + amount;
    }
}

public class Main {
    static ArrayList<Expense> expenses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n--- Personal Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. Display All Expenses");
            System.out.println("3. Display Total Expenses");
            System.out.println("4. Display Expenses by Category");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    displayAllExpenses();
                    break;
                case 3:
                    displayTotalExpenses();
                    break;
                case 4:
                    displayByCategory();
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void addExpense() {
        System.out.print("Enter category (e.g., Food, Travel, Bills): ");
        String category = sc.nextLine();
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        Expense expense = new Expense(category, amount, date);
        expenses.add(expense);
        System.out.println("Expense added successfully!");
    }

    static void displayAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
        } else {
            System.out.println("--- All Expenses ---");
            for (Expense ex : expenses) {
                System.out.println(ex);
            }
        }
    }

    static void displayTotalExpenses() {
        double total = 0;
        for (Expense ex : expenses) {
            total += ex.amount;
        }
        System.out.println("Total Expenses: $" + total);
    }

    static void displayByCategory() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }

        ArrayList<String> categories = new ArrayList<>();
        for (Expense ex : expenses) {
            if (!categories.contains(ex.category)) {
                categories.add(ex.category);
            }
        }

        System.out.println("\n--- Expenses by Category ---");
        for (String category : categories) {
            double sum = 0;
            for (Expense ex : expenses) {
                if (ex.category.equalsIgnoreCase(category)) {
                    sum += ex.amount;
                }
            }
            System.out.println(category + ": $" + sum);
        }
    }
}









