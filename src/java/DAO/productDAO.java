package DAO;

//import package
import DB.Database;
import Object.Product;
import Object.Brand;

//import class for JDBC
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

//import class for java manage
import java.util.ArrayList;
import java.util.List;

public class productDAO {

    public List<Product> getProductList(String brandID) {
        //Declare
        String bug = "In getProductList(): ";
        String queryProduct = "SELECT * FROM products";
        if (!brandID.equals("")) {
            queryProduct += " WHERE brand_id = ?";
        }
        List<Product> listProd = new ArrayList<>();
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryProduct);
            if (!brandID.equals("")) {
                script.setString(1, brandID);
            }
            ResultList = script.executeQuery();

            //run all row of table's product
            while (ResultList.next()) {
                String Pid = ResultList.getString("productID");
                String Pname = ResultList.getString("productNAME");
                String Pdescription = ResultList.getString("description");
                int sold = ResultList.getInt("amount_sold");
                int left = ResultList.getInt("amount_available");
                if (brandID.equals("")) {
                    brandID = ResultList.getString("brand_id");
                }
                List<String> images = getImageUrls(Pid);
                double Pprice = ResultList.getDouble("unitPrice");
                String Porigin = ResultList.getString("origin");

                //add all data got from database to list Product
                listProd.add(new Product(Pid, Pname, Pdescription, sold, left, brandID, images, Pprice, Porigin));

            }//end while(product.next)

        } catch (SQLException e) {
            System.out.println(bug + "Query error! " + e.getMessage());
        } finally {
            //Close Connection and other
            if (ResultList != null) {
                try {
                    ResultList.close();
                } catch (SQLException RSe) {
                    System.out.println(bug + "Close error! " + RSe.getMessage());
                }
            }
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException PSe) {
                    System.out.println(bug + "Close script error! " + PSe.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException cone) {
                    System.out.println(bug + "Close Connection error! " + cone.getMessage());
                }
            }
        }
        return listProd;
    }

    public Product getProduct(String productID) {
        //Declare
        String bug = "In getProduct(): ";
        String queryProduct = "SELECT * FROM products WHERE productID = ?";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryProduct);
            script.setString(1, productID);
            ResultList = script.executeQuery();

            //run all row of table's product
            if (ResultList.next()) {
                String Pname = ResultList.getString("productNAME");
                String Pdescription = ResultList.getString("description");
                int sold = ResultList.getInt("amount_sold");
                int left = ResultList.getInt("amount_available");
                String brandID = ResultList.getString("brand_id");
                List<String> images = getImageUrls(productID);
                double Pprice = ResultList.getDouble("unitPrice");
                String Porigin = ResultList.getString("origin");

                //add all data got from database to list Product
                return new Product(productID, Pname, Pdescription, sold, left, brandID, images, Pprice, Porigin);
            }//end if(product.next)

        } catch (SQLException E) {
            System.out.println(bug + "Query error! " + E.getMessage());
        } finally {
            //Close Connection and other
            if (ResultList != null) {
                try {
                    ResultList.close();
                } catch (SQLException RSe) {
                    System.out.println(bug + "Close resultlist error! " + RSe.getMessage());
                }
            }
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException PSe) {
                    System.out.println(bug + "Close script error! " + PSe.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException cone) {
                    System.out.println(bug + "Close Connection product error! " + cone.getMessage());
                }
            }
        }
        return null;
    }

    public List<String> getImageUrls(String product_id) {
        //Declare
        String bug = "In getImageUrls(): ";
        String queryImage = "SELECT imageURL FROM images WHERE product_idi = ?";
        List<String> listURL = new ArrayList<>();

        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //Query table images
            script = connection.prepareStatement(queryImage);
            script.setString(1, product_id);//set ? = product_id
            ResultList = script.executeQuery();

            //run all row of table's images
            while (ResultList.next()) {
                String imageURL = ResultList.getString("imageURL");
                listURL.add(imageURL);
            }
        } catch (SQLException getiE) {
            System.out.println(bug + "Query error!" + getiE.getMessage());
        } finally {
            //Close Connection and other
            if (ResultList != null) {
                try {
                    ResultList.close();
                } catch (SQLException irsE) {
                    System.out.println(bug + "Close imageResult error! " + irsE.getMessage());
                }
            }
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException ipsE) {
                    System.out.println(bug + "Close script images error! " + ipsE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException icE) {
                    System.out.println(bug + "Close Connection images error! " + icE.getMessage());
                }
            }
        }
        return listURL;
    }

    public boolean insertImage(String imageID, String imageURL, String productID) {
        //Declare
        String bug = "In insertImage(): ";
        List<String> ExistedURL = getImageUrls(productID);
        String inserImage = "INSERT INTO images(imageID, imageURL, product_idi) VALUES (?, ?, ?)";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Start Connecting
            connection = Database.getConnection();
            script = connection.prepareStatement(inserImage);
            script.setString(1, imageID);
            script.setString(2, imageURL);
            script.setString(3, productID);

            //Check exist
            for (String each : ExistedURL) {
                if (imageURL.equals(each)) {
                    return false;
                }
            }

            //Else execute
            script.executeUpdate();
        } catch (SQLException addiE) {
            System.out.println(bug + "Insert images error! " + addiE.getMessage());
            return false;
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException ipsE) {
                    System.out.println(bug + "Close script images error! " + ipsE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException icE) {
                    System.out.println(bug + "Close Connection images error! " + icE.getMessage());
                }
            }
        }
        return true;
    }

    public boolean deleteImage(String imgID, String productID) {
        //Declare
        String bug = "In deleteImage(): ";
        String deleteImage = "DELETE FROM images WHERE product_idi = ?";

        //Default delete all product's img if url not equal "ALL"
        if (!imgID.equals("")) {
            deleteImage += " AND imageID = ?";
        }
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Start Connecting
            connection = Database.getConnection();
            script = connection.prepareStatement(deleteImage);
            script.setString(1, productID);//set product_idi? = productID
            if (!imgID.equals("")) {
                script.setString(2, imgID);//set imageID? = imgID
            }

            //Execute
            script.executeUpdate();
        } catch (SQLException diE) {
            System.out.println(bug + "Error delete image. " + diE.getMessage());
            return false;
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException ipsE) {
                    System.out.println(bug + "Close script images error! " + ipsE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException icE) {
                    System.out.println(bug + "Close Connection images error! " + icE.getMessage());
                }
            }
        }
        return true;
    }

    public List<Brand> getBrandList() {
        //Declare
        String bug = "In getBranList(): ";
        List<Brand> listBra = new ArrayList<>();
        String queryBrand = "SELECT * FROM brands";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Start Connecting
            connection = Database.getConnection();
            script = connection.prepareStatement(queryBrand);
            ResultList = script.executeQuery();
            while (ResultList.next()) {
                String brand_id = ResultList.getString("brandID");
                String brand_name = ResultList.getString("brandNAME");

                listBra.add(new Brand(brand_id, brand_name));
            }
        } catch (SQLException bE) {
            System.out.println(bug + "Query Brand Error! " + bE.getMessage());
        } finally {
            //Close Connection and other
            if (ResultList != null) {
                try {
                    ResultList.close();
                } catch (SQLException brsE) {
                    System.out.println(bug + "Close brandResult error! " + brsE.getMessage());
                }
            }
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException bpsE) {
                    System.out.println(bug + "Close script brand error! " + bpsE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException bcE) {
                    System.out.println(bug + "Close Connection brand error! " + bcE.getMessage());
                }
            }
        }
        return listBra;
    }

    public String getBrandName(String brandID) {
        //Declare
        String bug = "In getBrandName(): ";
        List<Brand> listBra = new ArrayList<>();
        String queryBrand = "SELECT brandNAME FROM brands WHERE brandID = ?";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Start Connecting
            connection = Database.getConnection();
            script = connection.prepareStatement(queryBrand);
            ResultList = script.executeQuery();
            if (ResultList.next()) {
                return ResultList.getString("brandNAME");
            }
        } catch (SQLException bE) {
            System.out.println(bug + "Query Brand Error! " + bE.getMessage());
        } finally {
            //Close Connection and other
            if (ResultList != null) {
                try {
                    ResultList.close();
                } catch (SQLException brsE) {
                    System.out.println(bug + "Close brandResult error! " + brsE.getMessage());
                }
            }
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException bpsE) {
                    System.out.println(bug + "Close script brand error! " + bpsE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException bcE) {
                    System.out.println(bug + "Close Connection brand error! " + bcE.getMessage());
                }
            }
        }
        return null;
    }

    public void insert(Product iSanPham) {
        //Declare                                  1          2           3       4         5           6              7                8
        String insert = "INSERT INTO products(productID, productNAME, brand_id, origin, unitPrice, description, amount_available, amount_sold) VALUE (?, ?, ?, ?, ?, ?, ?, ?)";
        String bug = "In insert(): ";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Start Connecting
            connection = Database.getConnection();
            script = connection.prepareStatement(insert);

            //Set received product to sql
            script.setString(1, iSanPham.getProductID());
            script.setString(2, iSanPham.getProductNAME());
            script.setString(3, iSanPham.getBrandID());
            script.setString(4, iSanPham.getOrigin());
            script.setDouble(5, iSanPham.getUnitPrice());
            script.setString(6, iSanPham.getDescription());
            script.setInt(7, iSanPham.getAmountLeft());
            script.setInt(8, iSanPham.getAmountSold());

            //Execute
            script.executeUpdate();
        } catch (SQLException iE) {
            System.out.println(bug + "Error insert product. " + iE.getMessage());
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException ipsE) {
                    System.out.println(bug + "Close script insert error! " + ipsE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException icE) {
                    System.out.println(bug + "Close Connection insert error! " + icE.getMessage());
                }
            }
        }
    }

    public void update(Product uSanPham) {
        //Declare                                        1               2               3               4                    5            6             7          8                   9
        String update = "UPDATE products SET productID = ?,productNAME = ?,description = ?,amount_sold = ?,amount_available = ?,brand_id = ?,unitPrice = ?,origin = ? WHERE productID = ?";
        String bug = "In update(): ";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Open connection
            connection = Database.getConnection();
            script = connection.prepareStatement(update);

            //Set received product to sql
            script.setString(1, uSanPham.getProductID());
            script.setString(2, uSanPham.getProductNAME());
            script.setString(3, uSanPham.getDescription());
            script.setInt(4, uSanPham.getAmountSold());
            script.setInt(5, uSanPham.getAmountLeft());
            script.setString(6, uSanPham.getBrandID());
            script.setDouble(7, uSanPham.getUnitPrice());
            script.setString(8, uSanPham.getOrigin());
            script.setString(9, uSanPham.getProductID());

            //Excute change data
            script.executeUpdate();

        } catch (SQLException uE) {
            System.out.println(bug + "Error update product. " + uE.getMessage());
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException PSe) {
                    System.out.println(bug + "Close script error! " + PSe.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException cone) {
                    System.out.println(bug + "Close Connection product error! " + cone.getMessage());
                }
            }
        }
    }

    public void delete(String id) {
        //Declare
        String bug = "In delete(): ";
        String delete = "DELETE FROM products WHERE productID = ?";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Open connection
            connection = Database.getConnection();
            script = connection.prepareStatement(delete);

            script.setString(1, id);//set productID? -> id

            //Excute channge data
            script.executeUpdate();
        } catch (SQLException dE) {
            System.out.println(bug + "Error delete product " + dE.getMessage());
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException PSe) {
                    System.out.println(bug + "Close script error! " + PSe.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException cone) {
                    System.out.println(bug + "Close Connection product error! " + cone.getMessage());
                }
            }
        }
    }

    public int countAll(String columnName, String tableName) {
        //Declare
        String bug = "In countAll(): ";
        String queryCount = "SELECT COUNT(*) AS " + columnName + " FROM " + tableName;
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryCount);
            ResultList = script.executeQuery();

            //run all row of table's product
            if (ResultList.next()) {
                return ResultList.getInt(columnName);

            }//end result.next

        } catch (SQLException E) {
            System.out.println(bug + "Query error! " + E.getMessage());
            return 999999999;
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
        return 999999999;
    }

    public int loadHighestProductId() {
        int highestId = 1;
        List<Product> listPro = getProductList("");
        if (listPro.isEmpty()) {
            return highestId;
        } else {
            for (int i = 0; i < listPro.size(); i++) {
                for (int j = i + 1; j < listPro.size(); j++) {
                    int currentId = Integer.parseInt(listPro.get(i).getProductID().substring(1));
                    int nextId = Integer.parseInt(listPro.get(j).getProductID().substring(1));

                    if (currentId + 1 != nextId) {
                        highestId = currentId;
                        return highestId;
                    } else {
                        highestId = nextId;
                        break;
                    }
                }
            }
        }
        return highestId;
    }

    //Test ket noi <=> run thu
//    public static void main(String[] args) {
//        productDAO Pmanage = new productDAO();
//        List<Product> listP = Pmanage.getProductList();
    
//        System.out.println(Ord.countAll("sanpham", "users"));
    
//        System.out.println(Pmanage.getProductImage("P0001"));
//        
//        System.out.println(Pmanage.getProduct("P0001"));
//        
//        for (Product each : listP) {
//            System.out.println(each.toString());
//        }
//    }
}
