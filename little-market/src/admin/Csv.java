package admin;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Csv {

    public void csvWriter(){
        try {
            String file = "stock.csv";
            FileWriter writer = new FileWriter(file);

            Product product = getProduct();

            writer.write(product.getId() + ',' + product.getName() + ',' + product.getPrice() + ',' + product.getQuantity() + System.lineSeparator());
            
            try {
                writer.close();
            } catch(IOException e) {
                e.printStackTrace();
            }

        } catch(IOException e) {
            e.printStackTrace();
        }
}

    public void csvReader() {

    }

    public Product getProduct() {
        String i = null;
        Scanner input = new Scanner(i);

        System.out.println("Product's name: ");
        String name = input.nextLine();

        System.out.println("Product's price: ");
        Double price = input.nextDouble();

        System.out.println("Amount of the Product: ");
        int quantity = input.nextInt();
        
        Product product = new Product(name, price, quantity);
        
        return product;
    }
}
