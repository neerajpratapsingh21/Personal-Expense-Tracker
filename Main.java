import java.time.LocalDate;
import java.util.Scanner;

import model.Expense;
import service.ExpenseService;

public class Main {
  public  void add(ExpenseService expenceService,Scanner sc){        
              int id ;
        double amount;
         String category;
         String description;
         String paymentMethod;
         String date ;
           
        System.out.print("Enter Expense ID: ");
        id=sc.nextInt();
        System.out.print("Enter Amount:");
        amount=sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Category:");
        category=sc.nextLine();
        System.out.print("Enter Description:");
        description=sc.nextLine();
        System.out.println("Enter Date (yyyy-MM-dd): ");
     date=sc.nextLine();
        System.out.print("Enter PaymentMethod:");
        paymentMethod=sc.nextLine();
         Expense expenses=new Expense(id, amount, category, description, LocalDate.parse(date), paymentMethod);
        expenceService.addExpenses(expenses);
  }
public void update(int id,Scanner sc,ExpenseService expenceService){
             double amount;
         String category;
         String description;
         String paymentMethod;
         String date;
        System.out.print("Enter Amount:");
        amount=sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Category:");
        category=sc.nextLine();
        System.out.print("Enter Description:");
        description=sc.nextLine();
        System.out.println("Enter Date (yyyy-MM-dd): ");
        date=sc.nextLine();
        System.out.print("Enter PaymentMethod:");
        paymentMethod=sc.nextLine();
  boolean done = expenceService.updateExpenses(id, amount, category, description, LocalDate.parse(date), paymentMethod);
  if(done)
  {
    System.out.println("Update Successfully..");
  }else{
    System.out.println("Sorry we Can'nt Update..Please  Enter Valid ID.");
  }
}
  
    public static void main(String[] args) {
     System.out.println("=======================================");
      System.out.println("   Personal Expense Tracker    ");
       System.out.println("=======================================");
       System.out.println();
       System.out.println("1. Add Expense ");
       System.out.println("2. View Expense ");
       System.out.println("3. Search Expenses ");
       System.out.println("4. Update Expenses ");
       System.out.println("5. Delete Expenses ");
        System.out.println("6. Filter Expenses ");
       System.out.println("0. Exit");
       Main obj=new Main();
        ExpenseService expenceService=new ExpenseService();
        Scanner sc=new Scanner(System.in);
        while(true){
        System.out.print("Enter Choice: ");
        int choice=sc.nextInt();
        if(choice==1){
      obj.add(expenceService,sc);
      System.out.println("Expense ADDED");
        }
        else if(choice==2){
          expenceService.viewExpenses();         
        }else if(choice==3){
         System.out.print("Enter ID:");
         int id=sc.nextInt();
        expenceService.searchExpenses(id);
        }else if(choice==4){
          System.out.print("Enter ID:");
         int id=sc.nextInt();
      
       obj.update(id, sc, expenceService);
        }else if(choice==5){
        System.out.println("Enter ID: ");
        int id =sc.nextInt();
        boolean status =expenceService.deleteExpense(id);
          if(status) System.out.println("Expense Deleted");
          else{ System.out.println("Expense Not Found ");}
       
        }else if(choice==6){
           System.out.println("<------- Filters ------->");
           System.out.printf("%n");
           System.out.println("1. Category ");
           System.out.println("2. Payment Method ");
           System.out.println("3. Date ");
           System.out.println("4. Amount ");
           System.out.println("5. Description ");
           System.out.println("0. Back ");
           System.out.printf("%n");
           while(true){
            System.out.println();
System.out.print("Select filter Type: ");
           int fiterType=sc.nextInt();
           sc.nextLine();
           if(fiterType==1){
            System.out.print("Enter Category: ");
            String category=sc.nextLine();
          expenceService.displayExpenses(expenceService.filterByCategory(category));
           }else if(fiterType==2){
            System.out.print("Enter Payment Method: ");
            String paymentMethod=sc.nextLine();
          expenceService.displayExpenses(expenceService.filterByPaymentMethod(paymentMethod));
           }else if(fiterType==3){
            System.out.print("Enter Date: ");
            String date=sc.nextLine();
          expenceService.displayExpenses(expenceService.filterByDate(LocalDate.parse(date)));
           }else if(fiterType==4){
            System.out.print("Enter Amount Range: ");
            System.out.print("From ");
            int low=sc.nextInt();
            System.out.print(" To ");
            int high=sc.nextInt();
          expenceService.displayExpenses(expenceService.filterByAmountRange(low, high));
          sc.nextLine();
           }else if(fiterType==5){
            System.out.print("Enter Description : ");
            String description=sc.nextLine();
          expenceService.displayExpenses(expenceService.filterByDescription(description));
           }else if(fiterType==0){
             break;
           }else{
            System.out.println("Invalid Filter Type ! Please select a valid option (1-5 or 0 to exit).");
           }
           }
        }else if(choice==0){
        System.out.println("Thanks For Coming 🙌😍");
       break;
        }
        else{
          System.out.println("Invalid choice! Please select a valid option (1-6 or 0 to exit).");
          }
        }
    
    }

}
