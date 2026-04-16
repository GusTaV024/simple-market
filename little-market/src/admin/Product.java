package admin;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Product {
    
    private static final int MAX_ID = 10000;
    private static final Random r = new Random();
    private static final Set<Integer> usedId = new HashSet<>();

    private final int id;
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.id = generateId();
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    
    private static int generateId() {
        int id;

        do { 
            id = r.nextInt(MAX_ID);
        } while (usedId.contains(id)); 

        usedId.add(id);

        return id;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public int getQuantity() {
        return this.quantity;
    }
}

 
