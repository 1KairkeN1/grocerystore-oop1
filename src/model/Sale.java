package model;

public class Sale {
    private int saleID;
    private String customerName;
    private double totalAmount;
    private String date;

    public Sale(int saleID, String customerName, double totalAmount, String date){
        this.saleID = saleID;
        setCustomerName(customerName);
        setTotalAmount(totalAmount);
        setDate(date);
    }

    public int getSaleID() { return saleID; }
    public String getCustomerName(){ return customerName; }
    public double getTotalAmount(){ return totalAmount; }
    public String getDate(){ return date; }

    public void setSaleID(int saleID){ this.saleID = saleID; }


    public void setCustomerName(String customerName) {
        if (customerName != null && !customerName.trim().isEmpty()) {
            this.customerName = customerName;
        } else {
            System.out.println("Warning: customerName cannot be empty");
        }
    }


    public void setTotalAmount(double totalAmount) {
        if (totalAmount > 0) {
            this.totalAmount = totalAmount;
        } else {
            this.totalAmount = 0;
            System.out.println("Invalid totalAmount");
        }
    }


    public void setDate(String date) {
        if (date != null && !date.trim().isEmpty()) {
            this.date = date;
        } else {
            System.out.println("Warning: date cannot be empty");
        }
    }

    public void addItem(int quantity, Product product){
        if (quantity > 0) {
            this.totalAmount = this.totalAmount + (quantity * (product.getPrice()));
        } else {
            System.out.println("Invalid quantity");
        }

    }
    public void calculateTotal(double taxRate){
        if  (taxRate >= 0 && taxRate < 100){
        this.totalAmount = this.totalAmount + ((this.totalAmount*taxRate)/100);
    } else {
            System.out.println("Invalid taxRate");
        }
    }
@Override
    public String toString(){
        return "model.Sale{" + "ID = " + saleID + ", Name = " + customerName + ", Total = " + totalAmount + "₸ , Date = " + date + "}";
}
    }

