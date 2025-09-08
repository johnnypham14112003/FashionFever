package Object;

public class Brand {
    //Attributes
    private String brandID, brandNAME;
    
    //Constructor
    public Brand(){}

    public Brand(String brandID, String brandNAME) {
        this.brandID = brandID;
        this.brandNAME = brandNAME;
    }
    
    //Getter
    public String getBrandID() {
        return brandID;
    }

    public String getBrandNAME() {
        return brandNAME;
    }
    
    //Setter
    public void setBrandID(String brandID) {
        this.brandID = brandID;
    }

    public void setBrandNAME(String brandNAME) {
        this.brandNAME = brandNAME;
    }
}
