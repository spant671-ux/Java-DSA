package oops.encapsulation;

// EncapsulationDemo.java — Encapsulation in Java
//
// Encapsulation wraps data (fields) and behavior (methods) together,
// hides internal state with `private`, and exposes controlled access
// via validated `public` getters/setters or domain methods.

class BankAccount {
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(3000);
        account.withdraw(300);
        System.out.println(account.getBalance());

        Student s1 = new Student();
        s1.setMarks(80);
        System.out.println(s1.getMarks());
    }
}

class Student {
    private int marks;

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid Marks!");
        }
    }

    public int getMarks() {
        return marks;
    }
}
