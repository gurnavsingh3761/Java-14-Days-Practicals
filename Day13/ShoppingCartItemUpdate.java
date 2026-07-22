package Day13;

import java.util.Scanner;

class CartItem {

    String itemName;
    double unitPrice;
    int quantity;

    
    CartItem(String itemName, double unitPrice, int quantity) {
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    
    CartItem updateQuantity(int quantity) {
        this.quantity = quantity;
        return this;
    }

    
    double calculateAmount() {
        return unitPrice * quantity;
    }

    
    void displayCart() {
        System.out.println("\nCART ITEM");
        System.out.println("Item: " + itemName);
        System.out.printf("Unit Price: Rs. %.2f\n", unitPrice);
        System.out.println("Updated Quantity: " + quantity);
        System.out.printf("Current Total: Rs. %.2f\n", calculateAmount());
    }
}

public class ShoppingCartItemUpdate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Item: ");
	        String itemName = sc.nextLine();

	        System.out.print("Unit Price: ");
	        double unitPrice = sc.nextDouble();

	        System.out.print("Initial Quantity: ");
	        int initialQuantity = sc.nextInt();

	        System.out.print("Updated Quantity: ");
	        int updatedQuantity = sc.nextInt();

	        
	        CartItem item = new CartItem(itemName, unitPrice, initialQuantity);

	        
	        item.updateQuantity(updatedQuantity).displayCart();

	        sc.close();

	}

}