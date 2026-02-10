package model;

public class Customer {
    private int customerID;
    private String customerName;
    private String phoneNumber;
    private int loyaltyPoints;

    public Customer(int customerID, String customerName, String phoneNumber, int loyaltyPoints){
        this.customerID = customerID;
        setCustomerName(customerName);
        setPhoneNumber(phoneNumber);
        setLoyaltyPoints(loyaltyPoints);
    }
    public int getCustomerID(){ return customerID; }
    public String getCustomerName(){ return customerName; }
    public String getPhoneNumber(){ return phoneNumber; }
    public int getLoyaltyPoints(){ return loyaltyPoints; }

    public void setCustomerID(int customerID){ this.customerID = customerID; }


    public void setCustomerName(String customerName) {
        if (customerName != null && !customerName.trim().isEmpty()) {
            this.customerName = customerName;
        } else {
            System.out.println("Warning: customerName cannot be empty");
        }
    }
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber != null && !phoneNumber.trim().isEmpty()) {
            this.phoneNumber = phoneNumber;
        } else {
            System.out.println("Warning: phoneNumber cannot be empty");
        }
    }

    public void setLoyaltyPoints(int loyaltyPoints){
        if (loyaltyPoints > 0){
        this.loyaltyPoints = loyaltyPoints;
        } else {
            this.loyaltyPoints = 0;
            System.out.println("Invalid Points");
        }
    }

    public boolean isVIP(){
        if (loyaltyPoints > 100){
            return true;
        } else {
            return false;
        }
    }
    public String getContactInfo(){
        return "Name: " + customerName + "\n" + "Number: " + phoneNumber;
    }
@Override
    public String toString(){
        return "model.Customer{" + "ID = " + customerID + ", Name = '" + customerName + "', Number = " + phoneNumber + ", Points = " + loyaltyPoints + "}";
}
}
