package admin;

public class Test {
    public static void main(String[] args) {
        Product product = new Product("Banana", 5, 10);
        
        product.initializeId(product.getId());

        product.print();
    }
}
