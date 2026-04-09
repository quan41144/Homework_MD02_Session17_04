
import java.sql.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class OrderManager {
    String url = "jdbc:postgresql://localhost:5432/hwss1704";
    String username = "postgres";
    String password = "123456";
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
    public void addProduct(Product product) {
        String sql = "select * from addProduct(?, ?::numeric)";
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, product.getName());
            ps.setDouble(2, product.getPrice());
            ps.executeQuery();
            System.out.println("Added product " + product.getName());
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void updateCustomer(int customerId, Customer customer) {
        String sql = "call updateCustomer(?, ?, ?)";
        try (Connection con = connect();
            CallableStatement cs = con.prepareCall(sql);
        ) {
            cs.setInt(1, customerId);
            cs.setString(2, customer.getName());
            cs.setString(3, customer.getEmail());
            cs.execute();
            System.out.println("Updated customer " + customer.getName());
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void createOrder(Order order) {
        String sql = "call createOrder(?, ?::date, ?::numeric)";
        try (Connection con = connect();
             CallableStatement cs = con.prepareCall(sql)
        ) {
            cs.setInt(1, order.getCustomerId());
            cs.setDate(2, java.sql.Date.valueOf(order.getOrderDate()));
            cs.setDouble(3, order.getTotalAmount());
            cs.execute();
            System.out.println("Created order " + order.getOrderDate());
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public ArrayList<Order> listAllOrders() {
        ArrayList<Order> orders = new ArrayList<>();
        String sql = "select * from listAllOrders()";
        try (Connection con = connect();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                System.out.println("Customer: " + rs.getString("customer_name") +
                                    ", Date: " + rs.getDate("order_date") +
                                    ", Total: " + rs.getDouble("total_amount"));
            }
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return orders;
    }
    public void getOrdersByCustomer(int customerId) {
        String sql = "select * from getOrdersByCustomer(?)";
        try (Connection con = connect();
            PreparedStatement st = con.prepareStatement(sql)
        ) {
            st.setInt(1, customerId);
            try (ResultSet rs = st.executeQuery()) {
                boolean hasData = false;
                System.out.println("===== List Orders of Customer " + customerId + " =====");
                while (rs.next()) {
                    hasData = true;
                    int id = rs.getInt("order_id");
                    Date date = rs.getDate("order_date");
                    double amount = rs.getDouble("total_amount");
                    System.out.println("Order ID: " + id + ", order date: " + date.toString() + ", amount: " + amount);
                }
                if (!hasData) {
                    System.out.println("No Orders of Customer " + customerId);
                }
            }
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
