package onlineshopapp;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShopService implements ShopInterface {
	private List<Product> products = new ArrayList<>();
	private List<Cart> cart = new ArrayList<>();
	Scanner scan = new Scanner(System.in);

	public ShopService() {
        products.add(new Product(1, "Pen", 10));
        products.add(new Product(2, "Notebook", 50));
        products.add(new Product(3, "Bag", 500));
        products.add(new Product(4, "Shirt", 600));
        products.add(new Product(5, "Jeans", 1000));

	}


	public void showProducts() {

        for (Product p : products) {
            System.out.println(p);
        }

	}

	public Product findProductById(int id) {
		for (Product p : products) {
			if (p.id == id)
				return p;
		}
		return null;
	}

	public void addToCart(Product product, int quantity) {
		for (Cart item : cart) {
			if (item.product.id == product.id) {
				item.quantity += quantity;
				System.out.println("Quantity updated.");
				return;
			}
		}
		cart.add(new Cart(product, quantity));
		System.out.println("Product added to cart.");
	}

	public void viewCart() {
		if (cart.isEmpty()) {
			System.out.println("Cart is empty.");
			return;
		}
		double total = 0;
		System.out.println("Your Cart:");
		for (Cart item : cart) {
			System.out.println(item);
			total += item.product.price * item.quantity;
		}
		System.out.println("Total: " + total);
	}

	public void placeOrder() {
		if (cart.isEmpty()) {
			System.out.println("Cart is empty. Add items first.");
			return;
		}
		viewCart();
		cart.clear();
		System.out.println("Order placed successfully");
	}
}

