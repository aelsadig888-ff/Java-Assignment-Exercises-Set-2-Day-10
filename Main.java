
class Rectangle {
    double length;
    double width;

    double calculateArea() {
        return length * width;
    }
}

class Car {
    String brand;
    String model;
    int year;

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("----------------");
    }
}

class BankAccount {
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance = balance + amount;
    }

    void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {

        // Q42: Rectangle
        Rectangle rect = new Rectangle();
        rect.length = 10;
        rect.width = 5;

        System.out.println("Q42 - Rectangle");
        System.out.println("Area: " + rect.calculateArea());

        System.out.println("----------------");

        // Q43: Two Cars
        Car car1 = new Car();
        car1.brand = "Toyota";
        car1.model = "Corolla";
        car1.year = 2022;

        Car car2 = new Car();
        car2.brand = "BMW";
        car2.model = "X5";
        car2.year = 2024;

        System.out.println("Q43 - Cars");
        car1.displayDetails();
        car2.displayDetails();

        // Q44: Bank Account
        BankAccount account = new BankAccount();
        account.accountHolder = "Ahmed";
        account.balance = 500;

        System.out.println("Q44 - Bank Account");
        account.deposit(200);
        account.displayBalance();
    }
}
