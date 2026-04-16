package admin;
import java.util.ArrayList;
import java.util.Scanner;

public class Stock {

    static final ArrayList<Product> productList = new ArrayList<>();
    
    public void insertProduct() {

        Scanner input = new Scanner(System.in);
        
        System.out.print("Product's name: ");
        String name = input.nextLine();

        System.out.print("Product's price: ");
        Double price = input.nextDouble();

        System.out.print("Amount of the Product: ");
        int quantity = input.nextInt();
        
        Product newProduct = new Product(name, price, quantity);

        productList.add(newProduct);   
}

    public void removeProduct(Product product) {

        productList.remove(product);
    }

    public void showProducts() {

        for(Product p : productList) {
            System.out.println(p.getId() + " | " + p.getName() + " | " + p.getPrice() + " | " + p.getQuantity());
        }
    }

}
