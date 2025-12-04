import java.util.Scanner;

public class Driver {
    Scanner input = new Scanner(System.in);
    private Store store;

    public static void main(String[] args) {
        Driver driver = new Driver();
        driver.processOrder();
        driver.printProducts();
    }


    private void addProduct() {

        input.nextLine();  // dummy read of String to clear the buffer

        System.out.print("Enter the Product Name:  ");
        String productName = input.nextLine();

        System.out.print("Enter the Product Code:  ");
        int productCode = input.nextInt();

        System.out.print("Enter the Unit Cost:  ");
        double unitCost = input.nextDouble();

        System.out.print("Is this product in your current line (y/n): ");
        char currentProduct = input.next().charAt(0);
        boolean inCurrentProductLine =
                (currentProduct == 'y' || currentProduct == 'Y');

        boolean isAdded = store.add(
                new Product(productName, productCode, unitCost, inCurrentProductLine)
        );

        if (isAdded) {
            System.out.println("Product Added Successfully");
        } else {
            System.out.println("No Product Added");
        }
    }

    private void processOrder() {
        store = new Store();

        System.out.println("Do you want to add a product? (y/n)");
        char resp = input.next().toLowerCase().charAt(0);

        while (resp == 'y') {
            addProduct();

            System.out.println("Do you want to add a product? (y/n)");
            resp = input.next().toLowerCase().charAt(0);
        }
    }

    private void printProducts() {
        if (store == null) {
            System.out.println("No store initialised.");
        } else {
            System.out.println(store.listProducts());
        }
    }
}
