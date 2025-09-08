package DAO;

//import package
import DB.Database;
import Object.Cart;
import Object.User;

//import class for JDBC
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

//import class for java manage
import java.util.ArrayList;
import java.util.List;

public class userDAO {

    public List<Cart> getCartList(String userID) {
        //Declare
        String bug = "In getCartList(): ";
        String queryCart = "SELECT * FROM cart WHERE user_idc =?";
        List<Cart> listCart = new ArrayList<>();
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryCart);
            script.setString(1, userID);
            ResultList = script.executeQuery();

            //run all row of table's product
            while (ResultList.next()) {
                String Pid = ResultList.getString("product_idc");
                int quantity = ResultList.getInt("quantity");
                double sumPrice = ResultList.getDouble("sumPrice_c");

                //add all data got from database to list Product
                listCart.add(new Cart(userID, Pid, quantity, sumPrice));

            }//end while(orderDetail.next)

        } catch (SQLException e) {
            System.out.println(bug + "Query error! " + e.getMessage());
        } finally {
            //Close Connection and other
            if (ResultList != null) {
                try {
                    ResultList.close();
                } catch (SQLException rsE) {
                    System.out.println(bug + "Close Result error! " + rsE.getMessage());
                }
            }
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException psE) {
                    System.out.println(bug + "Close script error! " + psE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException conE) {
                    System.out.println(bug + "Close Connection error! " + conE.getMessage());
                }
            }
        }
        return listCart;
    }

    public boolean deleteCart(String userID, String productID) {
        //Declare
        String bug = "In deleteCart(): ";
        String deleteCart = "DELETE FROM cart WHERE user_idc =?";
        if (!productID.equals("")) {
            deleteCart += " AND product_idc = ?";
        }
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(deleteCart);
            script.setString(1, userID);
            if (!productID.equals("")) {
                script.setString(2, productID);
            }

            //execute
            script.executeUpdate();

        } catch (SQLException e) {
            System.out.println(bug + "Delete error! " + e.getMessage());
            return false;
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException psE) {
                    System.out.println(bug + "Close script error! " + psE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException conE) {
                    System.out.println(bug + "Close Connection error! " + conE.getMessage());
                }
            }
        }
        return true;
    }

    public boolean insertCart(Cart SanPham) {
        //Declare
        String bug = "In insertCart(): ";//     1           2           3         4
        String queryCart = "INSERT INTO cart(user_idc, product_idc, quantity, sumPrice_c) VALUES (?,?,?,?)";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryCart);
            script.setString(1, SanPham.getUserID());
            script.setString(2, SanPham.getProductID());
            script.setInt(3, SanPham.getQuantity());
            script.setDouble(4, SanPham.getSumPrice());

            //Execute
            script.executeUpdate();

        } catch (SQLException e) {
            System.out.println(bug + "Insert error! " + e.getMessage());
            return false;
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException psE) {
                    System.out.println(bug + "Close script error! " + psE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException conE) {
                    System.out.println(bug + "Close Connection error! " + conE.getMessage());
                }
            }
        }
        return true;
    }

    public boolean updateCart(Cart SanPhamMoi) {
        //Declare
        String bug = "In updateCart(): ";//     1           2
        String queryCart = "UPDATE cart SET quantity = ?, sumPrice_c = ? WHERE user_idc = ? AND product_idc = ?";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryCart);
            script.setInt(1, SanPhamMoi.getQuantity());
            script.setDouble(2, SanPhamMoi.getSumPrice());
            script.setString(3, SanPhamMoi.getUserID());
            script.setString(4, SanPhamMoi.getProductID());

            //Execute
            script.executeUpdate();

        } catch (SQLException e) {
            System.out.println(bug + "Update error! " + e.getMessage());
            return false;
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException psE) {
                    System.out.println(bug + "Close script error! " + psE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException conE) {
                    System.out.println(bug + "Close Connection error! " + conE.getMessage());
                }
            }
        }
        return true;
    }

    public User getUser(String userID, String userNAME, String userPASSWORD) {
        //Declare
        String bug = "In getUser(): ";
        String queryUser = "SELECT * FROM users WHERE";
        if (!userID.equals("")) {
            queryUser += " userID = ?";
        } else if (userID.equals("") && !userNAME.equals("") && !userPASSWORD.equals("")) {
            queryUser += " userNAME = ? AND userPASSWORD = ?";
        }
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryUser);
            if (!userID.equals("")) {
                script.setString(1, userID);
            } else if (userID.equals("") && !userNAME.equals("") && !userPASSWORD.equals("")) {
                script.setString(1, userNAME);
                script.setString(2, userPASSWORD);
            }

            ResultList = script.executeQuery();

            //run all row of table's product
            if (ResultList.next()) {
                if (userID.equals("")) {
                    userID = ResultList.getString("userID");
                }
                if (userNAME.equals("") || userPASSWORD.equals("")) {
                    userNAME = ResultList.getString("userNAME");
                    userPASSWORD = ResultList.getString("userPASSWORD");
                }
                String UserRole = ResultList.getString("userROLE");
                String FullName = ResultList.getString("fullname");
                String Address = ResultList.getString("address");
                String Email = ResultList.getString("mail");
                String Phone = ResultList.getString("phone");

                //add all data got from database to list Product
                return new User(userID, userNAME, userPASSWORD, UserRole, FullName, Address, Phone, Email);
            }//end if orderDetail.next)

        } catch (SQLException E) {
            System.out.println(bug + "Query error! " + E.getMessage());
        } finally {
            //Close Connection and other
            if (ResultList != null) {
                try {
                    ResultList.close();
                } catch (SQLException rsE) {
                    System.out.println(bug + "Close Result error! " + rsE.getMessage());
                }
            }
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException psE) {
                    System.out.println(bug + "Close script error! " + psE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException conE) {
                    System.out.println(bug + "Close Connection error! " + conE.getMessage());
                }
            }
        }
        return null;
    }

    public boolean insertUser(User NguoiDungMoi) {
        //Declare
        String bug = "In insertUser(): ";//     1           2           3         4         5       6       7       8
        String queryCart = "INSERT INTO users(userID, userNAME, userPASSWORD, userROLE, fullname, address, mail, phone) VALUES (?,?,?,?,?,?,?,?)";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryCart);
            script.setString(1, NguoiDungMoi.getUserID());
            script.setString(2, NguoiDungMoi.getUserNAME());
            script.setString(3, NguoiDungMoi.getUserPASSWORD());
            script.setString(4, NguoiDungMoi.getUserROLE());
            script.setString(5, NguoiDungMoi.getFullname());
            script.setString(6, NguoiDungMoi.getAddress());
            script.setString(7, NguoiDungMoi.getMail());
            script.setString(8, NguoiDungMoi.getPhone());
            

            //Execute
            script.executeUpdate();

        } catch (SQLException e) {
            System.out.println(bug + "Insert error! " + e.getMessage());
            return false;
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException psE) {
                    System.out.println(bug + "Close script error! " + psE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException conE) {
                    System.out.println(bug + "Close Connection error! " + conE.getMessage());
                }
            }
        }
        return true;
    }

    //Test ket noi <=> run thu
    public static void main(String[] args) {
        userDAO User = new userDAO();
        System.out.println(User.getUser("ff001", "", ""));

//        System.out.println(Ord.getOrdDetail("Ord00001", "P0004"));
//        for (OrderDetail each : listO) {
//            System.out.println(each.toString());
//        }
    }
}
