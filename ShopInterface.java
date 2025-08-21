package onlineshopapp;

public interface ShopInterface {
	   
    public void showProducts();

    public Product findProductById(int id);

    public void addToCart(Product product, int quantity);

    public void viewCart();

    public void placeOrder();

}
