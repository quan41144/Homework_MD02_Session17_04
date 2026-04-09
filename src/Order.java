import java.sql.Date;
import java.time.LocalDate;

public class Order {
    private int id;
    private int customerId;
    private LocalDate orderDate;
    private double totalAmount;
    public Order(int customerId, LocalDate orderDate, double totalPrice) {
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.totalAmount = totalPrice;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalPrice) {
        this.totalAmount = totalPrice;
    }
    @Override
    public String toString() {
        return "ID: " + id + ", CustomerId: " + customerId + ", OrderDate: " + orderDate + ", TotalPrice: " + totalAmount;
    }
}
