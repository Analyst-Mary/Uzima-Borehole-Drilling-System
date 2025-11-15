import javax.swing.*;
import java.sql.*;
import java.util.*;

public class UzimaDatabase {
    private static final String jdbcUrl = "jdbc:mysql://localhost:3306/uzima_borehole_db";
    private static final String username = "root";
    private static final String password = "@Mm171334";


    //////////////////////////////////
    // DATABASE CONNECTION
    ////////////////////////////////////
    public static Connection connect() throws SQLException, ClassNotFoundException {
        // Load the MySQL JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        // Establish connection
        return DriverManager.getConnection(jdbcUrl, username, password);
    }


                    //////////////////////////////////////////////
                 //      ADMIN LOGIC
                    //////////////////////////////////////////////

    public static void insertAdmin(String admin, String uniqueKey, String password) {
        String sql = "INSERT INTO admin (admin, uniqueKey, password) VALUES (?, ?, ?)";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            // Set parameters
            pstmt.setString(1, admin);
            pstmt.setString(2, uniqueKey);
            pstmt.setString(3, password);

            // Execute the insert command
            pstmt.executeUpdate();
            System.out.println("Admin inserted successfully!");
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error while inserting admin!");
            e.printStackTrace();
        }
    }

    public static boolean checkAdminCredentials(String uniqueKey, String password) {
        String sql = "SELECT * FROM admin WHERE uniqueKey = ?";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, uniqueKey);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String storedPassword = rs.getString("password");
                return storedPassword.equals(password);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return false;
    }


                    //////////////////////////////////////////////
                            // USER LOGIC
                    //////////////////////////////////////////////

    public static boolean userExists(String username, String email) {
        String sql = "SELECT * FROM users WHERE username = ? OR email = ?";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, email);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void insertUser(String username, String email, String password) {
        String sql = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            // Set parameters
            pstmt.setString(1, username);
            pstmt.setString(2, email);
            pstmt.setString(3, password);

            // Execute the insert command
            pstmt.executeUpdate();
            System.out.println("User inserted successfully!");
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error while inserting user!");
            e.printStackTrace();
        }
    }

    public static boolean checkCredentials(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String storedPassword = rs.getString("password");
                return storedPassword.equals(password);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Customer
    public static boolean customerExists(String fullname, String phone) {
        String sql = "SELECT * FROM customers WHERE fullname = ? OR phone = ?";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, fullname);
            pstmt.setString(2, phone);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void insertCustomer (String fullname, String phone, String address, String boreholeLocation,String customerCategory, String surveyFee, String localAuthorityFee) {
        String sql = "INSERT INTO customers (fullname, phone, address, boreholeLocation,customerCategory, surveyFee, localAuthorityFee) VALUES (?, ?, ?, ?,?,?,?)";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1,fullname);
            pstmt.setString(2,phone);
            pstmt.setString(3,address);
            pstmt.setString(4,boreholeLocation);
            pstmt.setString(5, customerCategory);
            pstmt.setString(6, surveyFee);
            pstmt.setString(7, localAuthorityFee);

            // Execute the insert command
            pstmt.executeUpdate();
            System.out.println("Client details inserted successfully!");
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error while inserting client details!");
            e.printStackTrace();
        }
    }


    public static void insertServices (String typeDrilling, String downPayment, String typePump, String pumpCost, String plumbing, String maintenance, String tax, String totalFee ) {
        String sql = "INSERT INTO services (typeDrilling, downPayment, typePump, pumpCost, plumbing, maintenance, tax, totalFee) VALUES (?, ?, ?, ?,?,?,?,?)";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1,typeDrilling);
            pstmt.setString(2,downPayment);
            pstmt.setString(3,typePump);
            pstmt.setString(4,pumpCost);
            pstmt.setString(5,plumbing);
            pstmt.setString(6,maintenance);
            pstmt.setString(7,tax);
            pstmt.setString(8,totalFee);

            // Execute the insert command
            pstmt.executeUpdate();
            System.out.println("Services details inserted successfully!");
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error while inserting services details!");
            e.printStackTrace();
        }
    }


    //              REPORT DATA FOR ADMIN

    // === CLIENTS ===
    private static double parseFee(String fee) {
        if (fee == null || fee.isEmpty()) return 0;
        fee = fee.replace("KES", "").replace(",", "").trim();
        try {
            return Double.parseDouble(fee);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static List<Object[]> getAllClients() {
        List<Object[]> data = new ArrayList<>();
        String sql = "SELECT c.fullname, s.totalFee FROM customers c " +
                "JOIN services s ON c.idcustomers = s.idservices";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                String totalFeeStr = rs.getString("totalFee"); // read as string
                double totalFee = parseFee(totalFeeStr);       // convert to double safely
                data.add(new Object[]{
                        rs.getString("fullname"),
                        totalFee
                });
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return data;
    }


    // === PLUMBING ===
    public static List<Object[]> getAllPlumbing() {
        List<Object[]> data = new ArrayList<>();
        String sql = "SELECT c.fullname, s.plumbing FROM customers c " +
                "JOIN services s ON c.idcustomers = s.idservices";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                double plumbing = parseFee(rs.getString("plumbing"));
                data.add(new Object[]{
                        rs.getString("fullname"),
                        plumbing
                });
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return data;
    }

    public static double getTotalPlumbingCharges() {
        double total = 0;
        String sql = "SELECT SUM(plumbing) AS total FROM services";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                total = rs.getDouble("total");
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return total;
    }

    // === TAX ===
    public static List<Object[]> getAllTaxes() {
        List<Object[]> data = new ArrayList<>();
        String sql = "SELECT c.fullname, s.tax FROM customers c " +
                "JOIN services s ON c.idcustomers = s.idservices";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                double tax = parseFee(rs.getString("tax"));
                data.add(new Object[]{
                        rs.getString("fullname"),
                        tax
                });
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return data;
    }

    // === FEES ===
    public static List<Object[]> getAllFees() {
        List<Object[]> data = new ArrayList<>();
        String sql = "SELECT fullname, surveyFee, localAuthorityFee FROM customers";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                double surveyFee = parseFee(rs.getString("surveyFee"));
                double localAuthorityFee = parseFee(rs.getString("localAuthorityFee"));
                data.add(new Object[]{
                        rs.getString("fullname"),
                        surveyFee,
                        localAuthorityFee
                });
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return data;
    }

    public static double getTotalFees() {
        double total = 0;
        String sql = "SELECT SUM(surveyFee + localAuthorityFee) AS total FROM customers";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                total = rs.getDouble("total");
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return total;
    }

    // === REVENUE ===
    public static List<Object[]> getAllRevenue() {
        List<Object[]> data = new ArrayList<>();
        String sql = "SELECT c.fullname, s.tax FROM customers c " +
                "JOIN services s ON c.idcustomers = s.idservices";

        try (Connection connection = connect();
             PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                double taxAmount = parseFee(rs.getString("tax"));
                data.add(new Object[]{
                        rs.getString("fullname"),
                        taxAmount
                });
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return data;
    }
}