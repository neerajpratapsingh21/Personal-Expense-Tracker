# Personal Expense Tracker

A **menu-driven, console-based expense management application** built using **Core Java**. It helps users record, view, search, update, delete, and filter personal expenses.

## Overview
This project applies Core Java concepts in a practical application. Users interact with the program through a console menu and manage expense records using search and filtering options.

## Key Features
- Add a new expense.
- View all expenses.
- Search expenses.
- Update an existing expense.
- Delete an expense.
- Filter expenses by category.
- Filter expenses by payment method.
- Filter expenses by date.
- Filter expenses by description.
- Filter expenses by amount range.

## Technology and Concepts
- Java
- Core Java and Object-Oriented Programming (OOP)
- Console-based, menu-driven application
- Java Collections **(keep this line only if your current code uses collections such as ArrayList or HashMap)**

## Application Workflow

```text
Start Application
       |
   Display Menu
       |
 Select an Operation
       |
       +--> Add Expense
       +--> View Expenses
       +--> Search Expenses
       +--> Update Expense
       +--> Delete Expense
       +--> Filter Expenses
       |
 Return to Menu / Exit
```

## Project Structure
The project uses separate classes for expense data, operations, and program execution:

```text
src/
├── Expense.java
├── ExpenseService.java
└── Main.java
```

- **Expense** – represents an expense record and its details.
- **ExpenseService** – contains add, view, search, update, delete, and filter operations.
- **Main** – runs the application and provides the menu-driven console interaction.

Adjust the folder tree if your repository has a different package or directory structure.

## How to Run
1. Clone or download this repository.
2. Open it in a Java IDE, or navigate to the source folder.
3. Compile the Java source files.
4. Run the class containing the `main` method (`Main` in this project).

For a simple source layout without package declarations:

```bash
javac *.java
java Main
```

If your files use packages or a different folder structure, run them using the appropriate package/class path or use your IDE.

## What I Learned
- Applying OOP concepts in a practical Java project.
- Separating data representation and operations into classes.
- Implementing add, view, search, update, and delete functionality.
- Building reusable search and filter operations.
- Creating a menu-driven console application.

## Scope
This is a Core Java console application. It is not presented as a Spring Boot or web application, and this README does not claim JDBC or database integration.

## Future Improvements
- Add persistent storage if database support is introduced.
- Add input validation and more test cases.
- Improve the console user experience.

## Author
**Neeraj Pratap Singh**
