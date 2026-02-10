package menu;

import database.ProductDAO;
import exception.InvalidInputException;
import model.*;

import java.util.Scanner;
import java.util.ArrayList;

public class GSMenu implements Menu {

    private Scanner input;
    private ProductDAO productDAO;

    public GSMenu()  {
        this.input = new Scanner(System.in);
        this.productDAO = new ProductDAO();


    @Override
    public void menuInterface(){
        System.out.println("\n========================================");
        System.out.println(" GROCERY STORE MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Food");
        System.out.println("2. View Food");
        System.out.println("3. Add Clothes");
        System.out.println("4. View Clothes");
        System.out.println("5. View All Products");
        System.out.println("0. Exit");
        System.out.println("========================================");

    }

    @Override
    public void run(){
        boolean running = true;
        while(running){
            menuInterface();
            System.out.print("Enter choice:");
            try {
                int choice = input.nextInt();
                input.nextLine();

                switch (choice){
                    case 1: addFood(); break;
                    case 2: viewFood(); break;
                    case 3: addClothes(); break;
                    case 4: viewClothes(); break;
                    case 5: viewAllProducts(); break;
                    case 0: running = false; break;
                    default: System.out.println("Invalid choice");
                }
            } catch (Exception e){
                System.out.println("Error: " + e.getMessage());
                input.nextLine();
            }
        }
        input.close();
    }

    private void addFood(){
        try {
            System.out.print("Type: ");
            String type = input.nextLine();

            System.out.print("Name: ");
            String name = input.nextLine();

            System.out.print("Price: ");
            double price = input.nextDouble();
            input.nextLine();

            System.out.print("Stock: ");
            boolean stock = input.nextBoolean();
            input.nextLine();

            System.out.print("Expiration: ");
            String expiration = input.nextLine();


            System.out.print("Calories: ");
            int calories = input.nextInt();
            input.nextLine();

            products.add(new FoodProduct(type, name, price, stock, expiration, calories));

        } catch (InvalidInputException e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewFood(){
        System.out.println("--- ALL FOODS---");
        int foodCount = 0;
        int foodCount1 = 0;
        System.out.println("TOTAL ITEMS:" + products.size());

            for (int i = 0; i < products.size(); i++) {
                Product productitem =  products.get(foodCount);
                if (productitem instanceof FoodProduct) {
                    System.out.println(foodCount1 + 1 + "." + products.get(foodCount));
                    foodCount1++;
                }
                foodCount++;
            }
    }

    private void addClothes() {
        try {
            System.out.print("Type: ");
            String type = input.nextLine();

            System.out.print("Name: ");
            String name = input.nextLine();

            System.out.print("Price: ");
            double price = input.nextDouble();
            input.nextLine();

            System.out.print("Stock: ");
            boolean stock = input.nextBoolean();
            input.nextLine();

            System.out.print("Brand: ");
            String brand = input.nextLine();


            System.out.print("Size: ");
            String size = input.nextLine();

            products.add(new Clothing(type, name, price, stock, brand, size));

        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    private void viewClothes(){
        System.out.println("--- ALL CLOTHES---");
        int CCount = 0;
        int CCount1 = 0;
        System.out.println("TOTAL ITEMS:" + products.size());

        for (int i = 0; i < products.size(); i++) {
            Product productitem =  products.get(CCount);
            if (productitem instanceof Clothing) {
                System.out.println(CCount1 + 1 + "." + products.get(CCount));
                CCount1++;
            }
            CCount++;
        }
    }

    private void viewAllProducts(){
        System.out.println("\n--- POLYMORPHISM: All Products---");
        for (Product s: products){
            s.displayCategory();
            try{
                s.applyDiscount(20);
            } catch(InvalidInputException e){
                System.out.println("Error: " + e.getMessage());
            }
        }
        }

    private void UpdateProducts(){
        System.out.println("Enter product ID to update: ");

        int productId = input.nextInt();
        input.nextLine();

        Product existingProduct = productDAO.getAllProducts();

        if (existingProduct == null){
        System.out.println("No existing products");
        return;

        System.out.println("Current info: ");
        System.out.println(existingProduct.toString());

        System.out.println("New Name: [" + existingProduct.getName() + "]: ");
        String newName = input.nextLine();
        if (newName.trim().isEmpty()){
            newName = existingProduct.getName();
        }

        System.out.println("New price: [" + existingProduct.getPrice() + "]: ");
        double newPrice = input.nextDouble();
        input.nextLine();
        if (newPrice < 0){
            newPrice = existingProduct.getPrice();
        }

        System.out.println("New stock: [" + existingProduct.getStock() + "]: "){
            boolean newStock = input.nextBoolean();
            }
        }
    }

    }
}

