package Day13;

import java.util.Scanner;

class Product {

    String productId;
    String name;
    double price;
    int quantity;

    
    Product(String productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

   
    double calculateTotalValue() {
        return price * quantity;
    }

   
    void displayProduct() {

        System.out.println("\nPRODUCT BILL");
        System.out.println("Product: " + productId + " - " + name);
        System.out.printf("Price: Rs. %.2f\n", price);
        System.out.println("Quantity: " + quantity);
        System.out.printf("Total Value: Rs. %.2f\n", calculateTotalValue());
    }
}

public class ProductBillingWithThis {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Product ID: ");
        String productId = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        System.out.print("Quantity: ");
        int quantity = sc.nextInt();

        Product p1 = new Product(productId, name, price, quantity);

        p1.displayProduct();

        sc.close();

	}

}