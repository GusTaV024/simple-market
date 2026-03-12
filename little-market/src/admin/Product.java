package admin;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Product {

    private String name;
    private double price;
    private int quantity;
    private int id;

    Random r = new Random();
    Set<Integer> used = new HashSet<>();

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public void initializeId() {
        int id;

        do { 
            id = r.nextInt(10000);
        } while (used.contains(id)); 

        this.id = id;
        used.add(id);
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getId() {
        return id;
    }
}
