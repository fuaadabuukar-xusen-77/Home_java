import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter details for first product:");
        System.out.print("Product ID: ");
        String id1 = input.nextLine();
        System.out.print("Product Name: ");
        String name1 = input.nextLine();
        System.out.print("Original Price: ");
        double price1 = input.nextDouble();
        System.out.print("Discount : ");
        double discount1 = input.nextDouble();

        input.nextLine(); // consume newline

        System.out.println("\nEnter details for second product:");
        System.out.print("Product ID: ");
        String id2 = input.nextLine();
        System.out.print("Product Name: ");
        String name2 = input.nextLine();
        System.out.print("Original Price: ");
        double price2 = input.nextDouble();
        System.out.print("Discount (%): ");
        double discount2 = input.nextDouble();

        // Create two product objects
        Products p1 = new Products(id1, name1, price1, discount1);
        Products p2 = new Products(id2, name2, price2, discount2);

        // Output section - clearer format
        System.out.println("\n line");
        System.out.println("        PRICE CALCULATION");


        printProductDetails(p1);

        printProductDetails(p2);


    }

    // Helper method for neat printing
    public static void printProductDetails(Products p) {
        System.out.println("Product Name       : " + p.getName());
        System.out.println("Original Price     : $" + p.getPrice());
        System.out.println("Discount Applied   : " + p.getDiscount() + "%");
        System.out.println("Price After Discount : $" + p.priceAfterDiscount());
        System.out.println("Final Price (with 5% VAT): $" + p.finalPrice());
    }
}
