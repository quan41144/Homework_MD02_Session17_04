import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderManager manager = new OrderManager();
        while (true) {
            System.out.println("============= MENU ==============");
            System.out.println("1. Add product");
            System.out.println("2. Update customer info");
            System.out.println("3. Create new Orders");
            System.out.println("4. Show Orders");
            System.out.println("5. Find Orders by Customer id");
            System.out.println("6. End");
            System.out.print("Your choice: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("Enter product name: ");
                    String productName = sc.nextLine();
                    System.out.print("Enter product price: ");
                    double productPrice = Double.parseDouble(sc.nextLine());
                    manager.addProduct(new Product(productName, productPrice));
                    System.out.println("Product added successfully.");
                    break;
                case 2:
                    System.out.print("Enter customer id to update info: ");
                    int customerId = Integer.parseInt(sc.nextLine());
                    System.out.println("Enter new customer name: ");
                    String newCustomerName = sc.nextLine();
                    System.out.print("Enter new customer email: ");
                    String newCustomerEmail = sc.nextLine();
                    manager.updateCustomer(customerId, new Customer(newCustomerName, newCustomerEmail));
                    System.out.println("Customer updated successfully.");
                    break;
                case 3:
                    System.out.print("Enter customer id to create new order: ");
                    int newCustomerId = Integer.parseInt(sc.nextLine());
                    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    try {
                        System.out.println("Enter new order date: ");
                        LocalDate newOrderDate = LocalDate.parse(sc.nextLine(), dtf);
                    System.out.print("Enter new order total amount: ");
                    double newOrderTotal = Double.parseDouble(sc.nextLine());
                    manager.createOrder(new Order(newCustomerId, newOrderDate, newOrderTotal));
                    System.out.println("Order created successfully.");
                    }
                    catch (DateTimeParseException e) {
                        System.out.println("Invalid date format.");
                    }
                    break;
                case 4:
                    System.out.println("Show Orders by Customer id:");
                    manager.listAllOrders().forEach(System.out::println);
                    break;
                case 5:
                    System.out.println("Find Orders by Customer id:");
                    int customerId2 = Integer.parseInt(sc.nextLine());
                    manager.getOrdersByCustomer(customerId2);;
                    break;
                case 6:
                    System.out.println("End!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}