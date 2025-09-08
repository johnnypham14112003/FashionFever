package Object;

import java.util.List;

public class Product {

    //Attributes
    private String productID, productNAME, description;
    private int amountSold, amountLeft;
    private String brandID;
    private List<String> imageUrl;
    private double unitPrice;
    private String origin;

    //Constructor
    public Product() {
    }

    public Product(String productID, String productNAME, String description, int amountSold, int amountLeft, String brandID, List<String> imageUrl, double unitPrice, String origin) {
        this.productID = productID;
        this.productNAME = productNAME;
        this.description = description;
        this.amountSold = amountSold;
        this.amountLeft = amountLeft;
        this.brandID = brandID;
        this.imageUrl = imageUrl;
        this.unitPrice = unitPrice;
        this.origin = origin;
    }

    //Getter
    public String getProductID() {
        return productID;
    }

    public String getProductNAME() {
        return productNAME;
    }

    public String getDescription() {
        return description;
    }

    public int getAmountSold() {
        return amountSold;
    }

    public int getAmountLeft() {
        return amountLeft;
    }

    public String getBrandID() {
        return brandID;
    }

    public List<String> getImageUrl() {
        return imageUrl;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public String getOrigin() {
        return origin;
    }

    //Setter
    public void setProductID(String productID) {
        this.productID = productID;
    }

    public void setProductNAME(String productNAME) {
        this.productNAME = productNAME;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAmountSold(int amountSold) {
        this.amountSold = amountSold;
    }

    public void setAmountLeft(int amountLeft) {
        this.amountLeft = amountLeft;
    }

    public void setBrandID(String brandID) {
        this.brandID = brandID;
    }

    public void setImageUrl(List<String> imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public void addImage(String path) {
        if (!this.imageUrl.contains(path)) {
            this.imageUrl.add(path);
        }
    }

    @Override
    public String toString() {
        return "Product{" + "productID=" + productID + ", productNAME=" + productNAME + ", description=" + description + ", amountSold=" + amountSold + ", amountLeft=" + amountLeft + ", brandID=" + brandID + ", imageUrl=" + imageUrl + ", unitPrice=" + unitPrice + ", origin=" + origin + '}';
    }
}
