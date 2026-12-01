package model;

import java.time.LocalDate;
/**
 * Expense
 */
public class Expense {
private int id;
private double amount;
private String category;
private String description;
private String paymentMethod;
private LocalDate date;

 public Expense( int id, double amount,String category,String description,LocalDate date,String paymentMethod){
    this.id=id;
    this.amount=amount;
    this.category=category;
    this.description=description;
    this.paymentMethod=paymentMethod;
    this.date=date;
}
public int getId(){
    return id;
}
public  double getAmount(){
    return amount;
}
 public String getCategory(){
    return category;
}
public  String getDescription(){
    return  description;
}
 public String getPaymentMethod(){
    return paymentMethod;
}
 public LocalDate getDate(){
    return date;
}
public void setDate(LocalDate date){
  this.date=date;
}
public void setAmount(double amount){
    this.amount=amount;
}
public void setCategory(String category){
    this.category=category;
}
public void setDescription(String description){
    this.description=description;
}
 public void setPaymentMethod(String paymentMethod){
    this.paymentMethod=paymentMethod;
}

@Override
public String toString() {
  
    return +id+"       "+amount+"        "+category+"           "+description+"          "+date+"           "+paymentMethod;
}
    
}