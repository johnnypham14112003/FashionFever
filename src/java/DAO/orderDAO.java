package DAO;

//import package
import DB.Database;
import Object.Order;
import Object.OrderDetail;

//import class for JDBC
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

//import class for java manage
import java.util.ArrayList;
import java.util.List;

public class orderDAO {

    public List<OrderDetail> getOrderDetailList(String orderID) {
        //Declare
        String bug = "In getOrderDetailList(): ";
        String queryOrderDetail = "SELECT * FROM orderDetail WHERE order_id=?";
        List<OrderDetail> listOrderProduct = new ArrayList<>();
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryOrderDetail);
            script.setString(1, orderID);
            ResultList = script.executeQuery();

            //run all row of table's product
            while (ResultList.next()) {
                String Pid = ResultList.getString("product_ido");
                int quantity = ResultList.getInt("quantity");
                double Subtotal = ResultList.getDouble("sumPrice_o");

                //add all data got from database to list Product
                listOrderProduct.add(new OrderDetail(orderID, Pid, quantity, Subtotal));

            }//end while(orderDetail.next)

        } catch (SQLException OlistE) {
            System.out.println(bug + "Query error! " + OlistE.getMessage());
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
        return listOrderProduct;
    }

    public OrderDetail getOrderDetail(String orderID, String productID) {
        //Declare
        String bug = "In getOrderDetail(): ";
        String queryOrderDetail = "SELECT * FROM orderDetail WHERE order_id = ? AND product_ido = ?";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryOrderDetail);
            script.setString(1, orderID);
            script.setString(2, productID);
            ResultList = script.executeQuery();

            //run all row of table's product
            if (ResultList.next()) {
                int quantity = ResultList.getInt("quantity");
                double Subtotal = ResultList.getDouble("sumPrice_o");

                //add all data got from database to list Product
                return new OrderDetail(orderID, productID, quantity, Subtotal);

            }//end while(orderDetail.next)

        } catch (SQLException ODE) {
            System.out.println(bug + "Query error! " + ODE.getMessage());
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

    public List<Order> getOrderList(String userID, String orderSTATUS) {
        //Declare
        String bug = "In getOrderList(): ";
        String queryOrder = "SELECT * FROM orders";
        if (!orderSTATUS.equals("")) {
            queryOrder += " WHERE orderSTATUS = ?";
        } else if (!userID.equals("")) {
            queryOrder += " WHERE user_ido = ?";
        }
        List<Order> listOrderProduct = new ArrayList<>();
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryOrder);
            if (!userID.equals("")) {
                script.setString(1, userID);
            } else if (!orderSTATUS.equals("")) {
                script.setString(1, orderSTATUS);
            }
            ResultList = script.executeQuery();

            //run all row of table's product
            while (ResultList.next()) {
                String Oid = ResultList.getString("orderID");
                String Uid = ResultList.getString("user_ido");
                String status = ResultList.getString("orderSTATUS");
                String note = ResultList.getString("note");
                Date orderDate = ResultList.getDate("orderDATE");
                double total = ResultList.getDouble("total");

                //add all data got from database to list Product
                listOrderProduct.add(new Order(Oid, Uid, status, note, orderDate, total));

            }//end if(order.next)

        } catch (SQLException OE) {
            System.out.println(bug + "Query error! " + OE.getMessage());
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
                    System.out.println(bug + "Close Connection Order error! " + conE.getMessage());
                }
            }
        }
        return listOrderProduct;
    }

    public Order getOrder(String orderID) {
        //Declare
        String bug = "In getOrder(): ";
        String queryOrder = "SELECT * FROM orders WHERE orderID = ?";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryOrder);
            script.setString(1, orderID);
            ResultList = script.executeQuery();

            //run all row of table's product
            if (ResultList.next()) {
                String Uid = ResultList.getString("user_ido");
                String status = ResultList.getString("orderSTATUS");
                String note = ResultList.getString("note");
                Date orderDate = ResultList.getDate("orderDATE");
                double total = ResultList.getDouble("total");

                //add all data got from database to list Product
                return new Order(orderID, Uid, status, note, orderDate, total);

            }//end if orderDetail.next)

        } catch (SQLException OlistE) {
            System.out.println(bug + "Query error! " + OlistE.getMessage());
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

    public void insertOrderDetail(OrderDetail SanPham) {
        //Declare                                   1           2         3         4
        String insert = "INSERT INTO orderDetail(order_id, product_ido, quantity, sumPrice_o) VALUES\n"
                + "(?, ?, ?, ?)";
        String bug = "In insertOrderDetail(): ";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        try {
            //Start Connecting
            connection = Database.getConnection();
            script = connection.prepareStatement(insert);

            //Set received product to sql
            script.setString(1, SanPham.getOrderID());
            script.setString(2, SanPham.getProductID());
            script.setInt(3, SanPham.getQuantity());
            script.setDouble(4, SanPham.getSubtotal());

            //Execute
            script.executeUpdate();
        } catch (SQLException e) {
        } finally {
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException psE) {
                    System.out.println(bug + "lose script error! " + psE.getMessage());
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
    }

    public void insertOrder(Order DonHang) {
        //Declare                              1         2         3         4        5        6
        String insert = "INSERT INTO orders(orderID, user_ido, orderSTATUS, note, orderDATE, total) VALUES\n"
                + "(?, ?, ?, ?, ?, ?)";
        String bug = "In insertOrder(): ";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        try {
            //Start Connecting
            connection = Database.getConnection();
            script = connection.prepareStatement(insert);

            //Set received product to sql
            script.setString(1, DonHang.getOrderID());
            script.setString(2, DonHang.getUserID());
            script.setString(3, DonHang.getStatus());
            script.setString(4, DonHang.getNote());
            script.setDate(5, DonHang.getOrderDATE());
            script.setDouble(6, DonHang.getTotal());

            //Execute
            script.executeUpdate();
        } catch (SQLException e) {
        } finally {
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException psE) {
                    System.out.println(bug + "Close script Order error! " + psE.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException conE) {
                    System.out.println(bug + "Close Connection Order error! " + conE.getMessage());
                }
            }
        }
    }

    public boolean deleteOrderDetail(String productID, String orderID) {
        //Declare
        String bug = "In deleteOrderDetail(): ";
        String delete = "DELETE FROM orderDetail WHERE product_ido = ?";
        if (!orderID.equals("")) {
            delete += " AND order_id = ?";
        }
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Open connection
            connection = Database.getConnection();
            script = connection.prepareStatement(delete);

            //Set ?
            script.setString(1, productID);
            if (!orderID.equals("")) {
                script.setString(2, orderID);
            }

            //Excute channge data
            script.executeUpdate();
        } catch (SQLException dE) {
            System.out.println(bug + "Error delete. " + dE.getMessage());
            return false;
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException PSe) {
                    System.out.println(bug + "Close script OrderDetail error! " + PSe.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException cone) {
                    System.out.println(bug + "Close Connection OrderDetail error! " + cone.getMessage());
                }
            }
        }
        return true;
    }

    public void deleteOrder(String orderID) {
        //Declare
        String bug = "In deleteOrder(): ";
        String delete = "DELETE FROM orders WHERE orderID = ?";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Open connection
            connection = Database.getConnection();
            script = connection.prepareStatement(delete);

            script.setString(1, orderID);//set productID? -> id

            //Excute channge data
            script.executeUpdate();
        } catch (SQLException dE) {
            System.out.println(bug + "Error delete. " + dE.getMessage());
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException PSe) {
                    System.out.println(bug + "Close script Order error! " + PSe.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException cone) {
                    System.out.println(bug + "Close Connection Order error! " + cone.getMessage());
                }
            }
        }
    }

    public void updateOrderDetail(OrderDetail SanPham) {
        //Declare                                    1           2                     3                  4
        String update = "UPDATE orderDetail SET quantity = ?, sumPrice_o = ? WHERE order_id = ? AND product_ido = ?";
        String bug = "In updateOrderDetail(): ";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Open connection
            connection = Database.getConnection();
            script = connection.prepareStatement(update);

            //Set received product to sql
            script.setInt(1, SanPham.getQuantity());
            script.setDouble(2, SanPham.getSubtotal());
            script.setString(3, SanPham.getOrderID());
            script.setString(4, SanPham.getProductID());

            //Excute change data
            script.executeUpdate();

        } catch (SQLException uoE) {
            System.out.println(bug + "Error update. " + uoE.getMessage());
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException PSe) {
                    System.out.println(bug + "Close script OrderDetail error! " + PSe.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException cone) {
                    System.out.println(bug + "Close Connection OrderDetail error! " + cone.getMessage());
                }
            }
        }
    }

    public void updateOrder(Order DonHang) {
        //Declare                                    1               2
        String update = "UPDATE orders SET orderSTATUS = ? WHERE orderID = ?";
        String bug = "In updateOrder(): ";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;

        try {
            //Open connection
            connection = Database.getConnection();
            script = connection.prepareStatement(update);

            //Set received product to sql
            script.setString(1, DonHang.getStatus());
            script.setString(2, DonHang.getOrderID());

            //Excute change data
            script.executeUpdate();

        } catch (SQLException uE) {
            System.out.println(bug + "Error update. " + uE.getMessage());
        } finally {
            //Close Connection and other
            if (script != null) {
                try {
                    script.close();
                } catch (SQLException PSe) {
                    System.out.println(bug + "Close script Order error! " + PSe.getMessage());
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException cone) {
                    System.out.println(bug + "Close Connection Order error! " + cone.getMessage());
                }
            }
        }
    }

    public String getOrderID(String userID, Date orderDATE) {
        //Declare
        String queryOrderDetail = "SELECT orderID FROM orders WHERE user_ido = ? AND orderDATE = ?";
        String bug = "In getOrderID(): ";
        //Connection
        Connection connection = null;
        //Query
        PreparedStatement script = null;
        ResultSet ResultList = null;

        try {
            //Connect database
            connection = Database.getConnection();

            //query table products
            script = connection.prepareStatement(queryOrderDetail);
            script.setString(1, userID);
            script.setDate(2, orderDATE);
            ResultList = script.executeQuery();

            //run all row of table's product
            if (ResultList.next()) {
                //return data got from database
                return ResultList.getString("orderID");

            }//end if(have order)

        } catch (SQLException ODE) {
            System.out.println(bug + "Query error! " + ODE.getMessage());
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

    public int loadHighestId() {
        int highestId = 1;
        List<Order> listOrder = getOrderList("", "");
        if (listOrder.isEmpty()) {
            return highestId;
        } else {
            for (int i = 0; i < listOrder.size(); i++) {
                for (int j = i + 1; j < listOrder.size(); j++) {
                    int currentId = Integer.parseInt(listOrder.get(i).getOrderID().substring(1));
                    int nextId = Integer.parseInt(listOrder.get(j).getOrderID().substring(1));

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
    public static void main(String[] args) {
        orderDAO Ord = new orderDAO();
        

//        System.out.println(Ord.getOrdDetail("Ord00001", "P0004"));
//        for (OrderDetail each : listO) {
//            System.out.println(each.toString());
//        }
    }
}
