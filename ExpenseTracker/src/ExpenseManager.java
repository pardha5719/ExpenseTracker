import com.google.gson.reflect.TypeToken;
import com.google.gson.Gson;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ExpenseManager {
    private List<Expense> expenses = new ArrayList<>();
    private final String filePath = "expenses.json";
    private final Gson gson = new Gson();

    public ExpenseManager() {
        loadExpenses();
    }

    private void loadExpenses() {
        try (Reader reader = new FileReader(filePath)) {
            expenses = gson.fromJson(reader, new TypeToken<List<Expense>>(){}.getType());
            if (expenses == null) expenses = new ArrayList<>();
        } catch (IOException e) {
            expenses = new ArrayList<>();
        }
    }

    private void saveExpenses() {
        try (Writer writer = new FileWriter(filePath)) {
            gson.toJson(expenses, writer);
        } catch (IOException e) {
            System.out.println("❌ Error saving expenses.");
        }
    }

    public void addExpense(double amount, String date, String note, String category) {
        if (!isValidDate(date)) {
            System.out.println("❌ Invalid date format.");
            return;
        }
        int id = expenses.size() + 1;
        expenses.add(new Expense(id, amount, date, note, category));
        saveExpenses();
        System.out.println("✅ Expense added.");
    }

    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }
        for (Expense e : expenses) {
            System.out.printf("[%d] ₹%.2f | %s | %s | %s%n", e.getId(), e.getAmount(), e.getDate(), e.getCategory(), e.getNote());
        }
    }

    public void updateExpense(int id, double amount, String date, String note, String category) {
        for (Expense e : expenses) {
            if (e.getId() == id) {
                if (amount > 0) e.setAmount(amount);
                if (isValidDate(date)) e.setDate(date);
                if (!note.isEmpty()) e.setNote(note);
                if (!category.isEmpty()) e.setCategory(category);
                saveExpenses();
                System.out.println("✅ Expense updated.");
                return;
            }
        }
        System.out.println("❌ Expense ID not found.");
    }

    public void deleteExpense(int id) {
        expenses.removeIf(e -> e.getId() == id);
        saveExpenses();
        System.out.println("✅ Expense deleted.");
    }

    public void summaryReport() {
        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
        System.out.printf("💰 Total Spent: ₹%.2f%n", total);

        Map<String, Double> byCategory = new HashMap<>();
        Map<String, Double> byMonth = new HashMap<>();

        for (Expense e : expenses) {
            byCategory.merge(e.getCategory(), e.getAmount(), Double::sum);
            String month = e.getDate().substring(0, 7);
            byMonth.merge(month, e.getAmount(), Double::sum);
        }

        System.out.println("\n📊 By Category:");
        byCategory.forEach((k, v) -> System.out.printf("  %s: ₹%.2f%n", k, v));

        System.out.println("\n📆 By Month:");
        byMonth.forEach((k, v) -> System.out.printf("  %s: ₹%.2f%n", k, v));
    }

    public void filterExpenses(String filterType, String value) {
        List<Expense> filtered = new ArrayList<>();

        if (filterType.equalsIgnoreCase("date")) {
            filtered = expenses.stream()
                .filter(e -> e.getDate().equals(value))
                .collect(Collectors.toList()); // ✅ Java 8 compatible
        } else if (filterType.equalsIgnoreCase("category")) {
            filtered = expenses.stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(value))
                .collect(Collectors.toList()); // ✅ Java 8 compatible
        }

        if (filtered.isEmpty()) {
            System.out.println("No matching expenses found.");
        } else {
            for (Expense e : filtered) {
                System.out.printf("[%d] ₹%.2f | %s | %s | %s%n",
                    e.getId(), e.getAmount(), e.getDate(), e.getCategory(), e.getNote());
            }
        }
    }


    private boolean isValidDate(String date) {
        try {
            LocalDate.parse(date);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}