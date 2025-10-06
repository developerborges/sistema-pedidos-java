package Application;



import Entities.*;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter cliente data:");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Birthdate (DD/MM/YYYY): ");
        String birthDateString = sc.nextLine();

        Client client = new Client(name, email, birthDateString);
        LocalDateTime moment = LocalDateTime.now();

        System.out.println("Enter order data: ");
        System.out.print("Status: ");
        OrderStatus status = OrderStatus.valueOf(sc.nextLine());

        Order order = new Order(moment, status, client);

        System.out.print("How many items to this order? ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i<=n;i++){
            System.out.println("Enter #"+i+" item data:");
            System.out.print("Product name: ");
            String productName  = sc.nextLine();
            System.out.print("Product price: ");
            double price = sc.nextDouble();
            System.out.print("Quantity: ");
            Integer quantity = sc.nextInt();
            sc.nextLine();
            Product p = new Product(productName, price);
            OrderItem oi = new OrderItem(quantity, p);
            order.addItem(oi);
        }

        System.out.println("\nORDER SUMMARY: ");
        System.out.println(order);




       sc.close();
    }
}