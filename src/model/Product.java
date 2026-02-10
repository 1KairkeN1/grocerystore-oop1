package model;

import exception.InvalidInputException;

public abstract class Product {
    protected int id;
    protected String type;
    protected String name;
    protected double price;
    protected boolean isInStock;

    public Product(String type, String name, double price, boolean isInStock) throws InvalidInputException {
        setType(type);
        setName(name);
        setPrice(price);
        setStock(isInStock);
    }

    public Product(int id, String type, String name, double price, boolean isInStock) throws InvalidInputException {
        setId(id);
        setType(type);
        setName(name);
        setPrice(price);
        setStock(isInStock);
    }

    public int getId() { return id; }
    public String getType() { return type; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public boolean getStock(){ return isInStock; }

    public void setType(String type){ this.type = type; }


    public void setName(String name) throws InvalidInputException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Name cannot be empty!");
        }
        this.name = name;
    }



    public void setPrice(double price) throws InvalidInputException{
        if (price < 0){
            throw new InvalidInputException("Price cannot be negative");
        }
        this.price = price;
    }

    public void setId(int id) throws InvalidInputException{
        if (id < 0){
            throw new InvalidInputException("Price cannot be negative");
        }
        this.id = id;
    }

    public void setStock(boolean isInStock){ this.isInStock = isInStock; }

    public boolean isExpensive(){
        if (price > 1000){
            return true;
        } else {
            return false;
        }
    }
    public void applyDiscount(double percentage) throws InvalidInputException {
        if (percentage < 0 || percentage > 100) {
            throw new InvalidInputException("Invalid percentage");
        }
        this.price = this.price * (1 - percentage / 100);
    }
    public abstract void displayCategory();

@Override
    public String toString(){
        return "model.Product{Type = " + type + ", name = '" + name + "', price = " + price + "₸, InStock = " + isInStock + "}";

}
}
