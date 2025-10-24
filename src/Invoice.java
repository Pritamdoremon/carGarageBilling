import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private final Customer customer;
    private final List<Service> servicesList;
    private double totalAmount;

    public Invoice(Customer customer) {
        this.customer = customer;
        this.servicesList = new ArrayList<>();
        this.totalAmount = 0;
    }

    public void addService(Service service) {
        servicesList.add(service);
        totalAmount += service.getPrice();
    }

    public void printInvoice() {
        System.out.println("---------------Invoice---------------");
        System.out.println("Customer: " + customer.getName() + " | Phone: " + customer.getPhone());
        System.out.println("Car Model: " + customer.getCar().getModel() + " | Car Number: " + customer.getCar().getCarNumber());
        System.out.println("Services:");
        for (int i = 0; i < servicesList.size(); i++) {
            System.out.println((i + 1) + ". " + servicesList.get(i).getName() + ": ₹" + servicesList.get(i).getPrice());
        }
        System.out.println("Total Amount: ₹" + totalAmount);
        System.out.println("Date: " + java.time.LocalDateTime.now());
        System.out.println("-------------Thank You---------------");
    }

    public List<Service> getServicesList() {
        return servicesList;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public Customer getCustomer() {
        return customer;
    }
}
