package model;

import exception.InvalidInputException;

public class Clothing extends Product {
    private String brand;
    private String size;

    public Clothing(String type, String name, double price, boolean isInStock, String brand, String size) throws InvalidInputException {
        super(type, name, price, isInStock);
        setBrand(brand);
        setSize(size);

    }

    public Clothing(int id, String type, String name, double price, boolean isInStock) throws InvalidInputException {
        super(id, type, name, price, isInStock);
    }

    public String getBrand() { return brand; }

    public String getSize() { return size; }

    public void setBrand(String brand) throws InvalidInputException {
        if (brand == null || brand.trim().isEmpty()){
            throw new InvalidInputException("Cannot be empty");
        }
        this.brand = brand;
    }

    public void setSize(String size) throws InvalidInputException {
        if (size == null || size.trim().isEmpty()){
            throw new InvalidInputException("Cannot be empty");
        }
        this.size = size;
    }

    @Override
    public void displayCategory() {
        System.out.println(getName() + " is clothing product");
    }

    @Override
    public void applyDiscount(double percentage) throws InvalidInputException{
        if (percentage < 0 || percentage > 100) {
            throw new InvalidInputException("Invalid percentage");
        }
        this.price = this.price * (1 - (percentage+5) / 100);
        System.out.println("extra 5% discount for clothes");
    }

    public boolean isLuxurious(){
        return price >= 50000;
    }

    public boolean isOversized(){
        return size.equalsIgnoreCase("XXL");
    }

    @Override
    public String toString(){
        return super.toString() +"| Brand: " + brand + ", Size: " + size;
    }
}