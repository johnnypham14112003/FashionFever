package Object;

public class OrderDetail {

    //Attributes
    private String orderID, productID;
    private int quantity;
    private double subtotal; //sum = quantity*unitPrice

    //Constructor
    public OrderDetail() {
    }

    public OrderDetail(String orderID, String productID, int quantity, double subtotal) {
        this.orderID = orderID;
        this.productID = productID;
        this.quantity = quantity;
        this.subtotal = subtotal;
    }

    //Getter
    public String getOrderID() {
        return orderID;
    }

    public String getProductID() {
        return productID;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return subtotal;
    }

    //Setter
    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
   

    @Override
    public String toString() {
        return "OrderDetail{" + "orderID=" + orderID + ", productID=" + productID + ", quantity=" + quantity + ", subtotal=" + subtotal + '}';
    }
}
