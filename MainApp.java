package onlineshopapp;
import java.util.Scanner;

public class MainApp {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		ShopService shop = new ShopService();

		System.out.println("======= Online Shopping App =======");
		System.out.println("1. View Products");
		System.out.println("2. Add to Cart");
		System.out.println("3. View Cart");
		System.out.println("4. Place Order");
		System.out.println("5. Exit");
		System.out.print("Choose any option: ");
		int choice = sc.nextInt();

		switch (choice) {
		case 1:
			shop.showProducts();
		case 2: {
			System.out.print("Enter Product ID: ");
			int id = sc.nextInt();
			System.out.print("Enter Quantity: ");
			int qty = sc.nextInt();
			Product p = shop.findProductById(id);
			if (p != null) {
				shop.addToCart(p, qty);
			} else {
				System.out.println("Product not found.");
			}
		}
		case 3:
			shop.viewCart();
		case 4:
			shop.placeOrder();
		case 5: {
			System.out.println("Thank you for Shopping");
			return;
		}
		default:
			System.out.println("Invalid choice.");
			sc.close();
		}

	}
}
