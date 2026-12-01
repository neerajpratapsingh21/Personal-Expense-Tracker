package service;


import java.time.LocalDate;
import java.util.ArrayList;

import model.Expense;

public class ExpenseService {
 private   ArrayList<Expense> expenses=new ArrayList<>();
   public void addExpenses(Expense e){
    expenses.add(e);
   }
   public void viewExpenses(){
    displayExpenses(expenses);
   }
   public void searchExpenses(int id){
      System.out.printf("%-5s %-12s %-15s %-25s %-15s %-15s%n",
        "ID", "Amount", "Category", "Description", "Date", "Payment");
        for(int i=0;i<expenses.size();i++){
         if(expenses.get(i).getId()==id){
            System.out.printf("%-5d %-12.2f %-15s %-25s %-15s %-15s\n",expenses.get(i).getId(),
      expenses.get(i).getAmount(),
      expenses.get(i).getCategory(),
      expenses.get(i).getDescription(),
      expenses.get(i).getDate(),
      expenses.get(i).getPaymentMethod());
      return ;
         } 
        }
        System.out.println("Expense with ID "+id+" not found 🙇‍♂️.");
   }
public boolean updateExpenses(int id,double amount,String category,String description,LocalDate date,String paymentMethod){
for(int i=0;i<expenses.size();i++){
   if(expenses.get(i).getId()==id){
      expenses.get(i).setAmount(amount);
      expenses.get(i).setCategory(category);
      expenses.get(i).setDescription(description);
      expenses.get(i).setDate(date);
      expenses.get(i).setPaymentMethod(paymentMethod);
       return true;
   }
}
return false;
}
 public boolean deleteExpense(int id){
   for(int i=0;i<expenses.size();i++){
      if(expenses.get(i).getId()==id){
         expenses.remove(i);
         return true;
      }
   }
   return false;
 }
 public ArrayList<Expense> filterByCategory(String category){
   ArrayList<Expense> fiterExpenses = new ArrayList<>();
   for(int i=0;i<expenses.size();i++){
      if(expenses.get(i).getCategory().equals(category)){
         fiterExpenses.add(expenses.get(i));
      }
   }
   return fiterExpenses;
 }
  public ArrayList<Expense> filterByPaymentMethod(String paymentMethod){
   ArrayList<Expense> fiterExpenses = new ArrayList<>();
   for(int i=0;i<expenses.size();i++){
      if(expenses.get(i).getPaymentMethod().equals(paymentMethod)){
         fiterExpenses.add(expenses.get(i));
      }
   }
   return fiterExpenses;
 }
  public ArrayList<Expense> filterByDate(LocalDate date){
   ArrayList<Expense> fiterExpenses = new ArrayList<>();
   for(int i=0;i<expenses.size();i++){
      if(expenses.get(i).getDate().equals(date)){
         fiterExpenses.add(expenses.get(i));
      }
   }
   return fiterExpenses;
 }
  public ArrayList<Expense> filterByDescription(String description){
   ArrayList<Expense> fiterExpenses = new ArrayList<>();
   for(int i=0;i<expenses.size();i++){
      if(expenses.get(i).getDescription().equals(description)){
         fiterExpenses.add(expenses.get(i));
      }
   }
   return fiterExpenses;
 }
  public ArrayList<Expense> filterByAmountRange(double amount1 ,double amount2){
   ArrayList<Expense> fiterExpenses = new ArrayList<>();
   for(int i=0;i<expenses.size();i++){
      if(amount1 <= expenses.get(i).getAmount() && expenses.get(i).getAmount() <= amount2){
         fiterExpenses.add(expenses.get(i));
      }
   }
   return fiterExpenses;
 }
 public void displayExpenses(ArrayList<Expense> expenses){
 System.out.printf("%-5s %-12s %-15s %-25s %-15s %-15s%n",
        "ID", "Amount", "Category", "Description", "Date", "Payment");
     for(int i=0;i<expenses.size();i++){
      System.out.printf("%-5d %-12.2f %-15s %-25s %-15s %-15s\n",expenses.get(i).getId(),
      expenses.get(i).getAmount(),
      expenses.get(i).getCategory(),
      expenses.get(i).getDescription(),
      expenses.get(i).getDate(),
      expenses.get(i).getPaymentMethod());
      
      }
 }
}
