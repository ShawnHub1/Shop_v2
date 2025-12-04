import java.util.ArrayList;

public class Store {

    //Create array list
    private ArrayList<Product> products;

    // Create constructor with no parameters
    public Store() {
        products = new ArrayList<Product>();
    }

    public boolean add(Product product) {
        return products.add(product);
    }

    public String listProducts() {
        if (products.isEmpty()) {
            return "No products in the store";
        } else {
            String listOfProducts = "";
            for (int i = 0; i < products.size(); i++) {
                listOfProducts += i + ": " + products.get(i) + "\n";
            }
            return listOfProducts;

        }
    }
}