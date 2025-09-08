package Object;

import java.sql.Date;

public class Order {

    //Attribute
    private String orderID, userID, status, note;
    private Date orderDATE;
    private double total;

    //Constructor
    public Order() {
    }

    public Order(String orderID, String userID, String status, String note, Date orderDATE, double total) {
        this.orderID = orderID;
        this.userID = userID;
        this.status = status;
        this.note = note;
        this.orderDATE = orderDATE;
        this.total = total;
    }

    //Getter
    public String getOrderID() {
        return orderID;
    }

    public String getUserID() {
        return userID;
    }

    public String getStatus() {
        return status;
    }

    public Date getOrderDATE() {
        return orderDATE;
    }

    public double getTotal() {
        return total;
    }

    public String getNote() {
        return note;
    }

    //Setter
    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setOrderDATE(Date orderDATE) {
        this.orderDATE = orderDATE;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Order{" + "orderID=" + orderID + ", userID=" + userID + ", status=" + status + ", note=" + note + ", orderDATE=" + orderDATE + ", total=" + total + '}';
    }


}
