Personal Expense Tracker (Java CLI)
A simple command-line application to manage personal expenses. Built in Java with file-based persistence using JSON.

 Features
*****************
- Add, view, update, and delete expenses
- Categorize expenses (e.g., food, travel, bills)
- Filter by date or category
- Summary reports by category and month
- Data saved in expenses.json using Gson
- 
 Requirements
******************
- Java 8 or higher
- Gson library
  
 Project Structure
*******************
ExpenseTracker/
├── Expense.java
├── ExpenseManager.java
├── Main.java
├── expenses.json

 How to Run
********************
- Download gson-2.10.1.jar and place it in a lib/ folder.
- Compile the project with: 
  javac -cp "lib/gson-2.10.1.jar" *.java
- Run the class file with: 
  java -cp ".;lib/gson-2.10.1.jar" Main

 Usage
**********************
Follow the on-screen menu to:
- Add new expenses with amount, date, note, and category
- View all expenses
- Update or delete by ID
- Filter by date or category
- View total and grouped summaries
  
 Data Format
***********************
Expenses are stored in expenses.json like this:
[
  {
    "id": 1,
    "amount": 200.0,
    "date": "2025-10-05",
    "note": "Dinner",
    "category": "Food"
  }
]



