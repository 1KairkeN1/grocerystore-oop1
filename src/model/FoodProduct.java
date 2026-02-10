package model;

import exception.InvalidInputException;

public class FoodProduct extends Product {
    private String expiryDate;
    private double calories;


    public FoodProduct(String type, String name, double price, boolean isInStock, String expiryDate, double calories) throws InvalidInputException {
        super(type, name, price, isInStock);
        setExpiryDate(expiryDate);
        setCalories(calories);
    }

    public FoodProduct(int id, String type, String name, double price, boolean isInStock) throws InvalidInputException {
        super(id, type, name, price, isInStock);
    }

    public String getExpiryDate(){ return expiryDate; }
    public double getCalories(){ return calories; }

    public void setExpiryDate(String expiryDate) throws InvalidInputException {
        if ( expiryDate == null || expiryDate.trim().isEmpty()){
            throw new InvalidInputException("Cannot be empty");
        }
        this.expiryDate = expiryDate;
    }
    public void setCalories(double calories) throws InvalidInputException {
        if (calories <= 0){
            throw new InvalidInputException("Cannot be 0 or negative");
        }
        this.calories = calories; }

    @Override
    public void displayCategory(){
        System.out.println(getName() + " is food product");
    }

    @Override
    public void applyDiscount(double percentage) throws InvalidInputException{
        if (percentage < 0 || percentage > 100) {
            throw new InvalidInputException("Invalid percentage");
        }
        this.price = this.price * (1 - (percentage + 15) / 100);
        System.out.println("Extra 15% discount for food products");
    }

    public void hasExpirationDate(){
        System.out.println(getName() + " has expiry date");
    }

    public void caloryLevel() {
        if (calories > 500) {
            System.out.println("High calories");
        } else {
            System.out.println("Low low calories");
        }
    }
    @Override
    public String toString(){
        return super.toString() + "| Expiration: " + expiryDate + ", Calories: " + calories;
    }


    }

