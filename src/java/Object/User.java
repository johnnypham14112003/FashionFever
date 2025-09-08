package Object;

public class User {

    //Declare
    private String userID, userNAME, userPASSWORD, userROLE, fullname, address, phone, mail;

    //Constructor
    public User() {
    }

    public User(String userID, String userNAME, String userPASSWORD, String userROLE, String fullname, String address, String phone, String mail) {
        this.userID = userID;
        this.userNAME = userNAME;
        this.userPASSWORD = userPASSWORD;
        this.userROLE = userROLE;
        this.fullname = fullname;
        this.address = address;
        this.phone = phone;
        this.mail = mail;
    }

    //Getter
    public String getUserID() {
        return userID;
    }

    public String getUserNAME() {
        return userNAME;
    }

    public String getUserPASSWORD() {
        return userPASSWORD;
    }

    public String getUserROLE() {
        return userROLE;
    }

    public String getFullname() {
        return fullname;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getMail() {
        return mail;
    }

    //Setter
    public void setUserID(String userID) {
        this.userID = userID;
    }

    public void setUserNAME(String userNAME) {
        this.userNAME = userNAME;
    }

    public void setUserPASSWORD(String userPASSWORD) {
        this.userPASSWORD = userPASSWORD;
    }

    public void setUserROLE(String userROLE) {
        this.userROLE = userROLE;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

}
