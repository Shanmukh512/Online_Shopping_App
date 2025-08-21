package onlineshopapp;

public class Cart {
    Product product;
    int quantity;

    public Cart(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public String toString() {
        return product.name + " x " + quantity + " = " + (product.price * quantity);
    }
}