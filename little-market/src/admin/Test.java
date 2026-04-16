package admin;

public class Test {
    
    public static void main(String[] args) {
        Stock s = new Stock();

        s.insertProduct();
        s.insertProduct();
        s.insertProduct();

        s.showProducts();
    }    
}
