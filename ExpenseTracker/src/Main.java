import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n📌 Expense Tracker Menu");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Summary Report");
            System.out.println("6. Filter Expenses");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    try {
                        System.out.print("Amount: ₹");
                        String amtStr = sc.nextLine();
                        double amt = Double.parseDouble(amtStr);

                        System.out.print("Date (YYYY-MM-DD): ");
                        String date = sc.nextLine();

                        System.out.print("Note: ");
                        String note = sc.nextLine();

                        System.out.print("Category: ");
                        String cat = sc.nextLine();

                        manager.addExpense(amt, date, note, cat);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Invalid amount.");
                    }
                    break;

                case "2":
                    manager.viewExpenses();
                    break;

                case "3":
                    try {
                        System.out.print("Expense ID to update: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("New amount (or leave blank to skip): ₹");
                        String amtStr = sc.nextLine();
                        double amt = amtStr.isEmpty() ? 0 : Double.parseDouble(amtStr);

                        System.out.print("New date (YYYY-MM-DD or blank): ");
                        String date = sc.nextLine();

                        System.out.print("New note (or blank): ");
                        String note = sc.nextLine();

                        System.out.print("New category (or blank): ");
                        String cat = sc.nextLine();

                        manager.updateExpense(id, amt, date, note, cat);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Invalid input.");
                    }
                    break;

                case "4":
                    try {
                        System.out.print("Expense ID to delete: ");
                        int id = Integer.parseInt(sc.nextLine());
                        manager.deleteExpense(id);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Invalid input.");
                    }
                    break;

                case "5":
                    manager.summaryReport();
                    break;

                case "6":
                    System.out.print("Filter by (date/category): ");
                    String type = sc.nextLine();
                    System.out.print("Enter value: ");
                    String val = sc.nextLine();
                    manager.filterExpenses(type, val);
                    break;

                case "7":
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}