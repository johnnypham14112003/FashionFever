package Object;

public class Cart {
    //Attributes
    private String userID, productID;
    private int quantity;
    private double SumPrice; //sum = quantity*unitPrice
    
    //Constructor
    public Cart() {
    }

    public Cart(String userID, String productID, int quantity, double SumPrice) {
        this.userID = userID;
        this.productID = productID;
        this.quantity = quantity;
        this.SumPrice = SumPrice;
    }
    
    //Getter
    public String getUserID() {
        return userID;
    }

    public String getProductID() {
        return productID;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSumPrice() {
        return SumPrice;
    }  
    
    //Setter
    public void setUserID(String userID) {
        this.userID = userID;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setSumPrice(double SumPrice) {
        this.SumPrice = SumPrice;
    }

    @Override
    public String toString() {
        return "Cart{" + "userID=" + userID + ", productID=" + productID + ", quantity=" + quantity + ", SumPrice=" + SumPrice + '}'+"\n";
    }
   
    
}
