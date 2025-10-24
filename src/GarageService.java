import config.DBConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GarageService {
    private final List<Service> availableService;

    public GarageService() {
        this.availableService = new ArrayList<>();
        loadServices();
    }

    private void loadServices() {
        availableService.add(new Service("Car Wash", 500));
        availableService.add(new Service("Oil Change", 700));
        availableService.add(new Service("Wheel Alignment", 300));
        availableService.add(new Service("Tyre Replacement", 3000));
        availableService.add(new Service("Puncture", 50));
    }

    public void createInvoice() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Customer Name: ");
        String name = sc.next();
        System.out.print("Enter Phone Number: ");
        String phone = sc.next();
        System.out.print("Enter Car Model: ");
        String carModel = sc.next();
        System.out.print("Enter Car Number: ");
        String carNumber = sc.next();

        Car car = new Car(carNumber, carModel);
        Customer customer = new Customer(name, phone, car);
        Invoice invoice = new Invoice(customer);

        System.out.println("Available Services:");
        for (int i = 0; i < availableService.size(); i++) {
            System.out.println((i + 1) + ". " + availableService.get(i).getName() + " - ₹" + availableService.get(i).getPrice());
        }

        while (true) {
            System.out.print("Enter service number to add or 0 to finish: ");
            int choice = sc.nextInt();
            if (choice == 0) break;
            if (choice > 0 && choice <= availableService.size()) {
                invoice.addService(availableService.get(choice - 1));
                System.out.println("Service Added.");
            } else {
                System.out.println("Invalid choice.");
            }
        }

        invoice.printInvoice();
        saveInvoiceToDB(invoice);
    }

    private void saveInvoiceToDB(Invoice invoice) {
        StringBuilder services = new StringBuilder();
        for (Service s : invoice.getServicesList()) {
            services.append(s.getName()).append(", ");
        }
        if (services.length() > 0) services.setLength(services.length() - 2);

        try (Connection conn = DBConfig.getConnection()) {
            String sql = "INSERT INTO invoices(customer_name, phone, car_model, car_number, services_used, total_amount) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, invoice.getCustomer().getName());
            pst.setString(2, invoice.getCustomer().getPhone());
            pst.setString(3, invoice.getCustomer().getCar().getModel());
            pst.setString(4, invoice.getCustomer().getCar().getCarNumber());
            pst.setString(5, services.toString());
            pst.setDouble(6, invoice.getTotalAmount());
            pst.executeUpdate();
            System.out.println("Invoice saved to database successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
