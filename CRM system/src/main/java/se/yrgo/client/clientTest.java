package se.yrgo.client;

import se.yrgo.domain.Call;
import se.yrgo.domain.Customer;
import se.yrgo.services.customers.CustomerManagementService;
import se.yrgo.services.customers.CustomerNotFoundException;

import java.util.List;

public class clientTest {
    private Customer testCustomer = new Customer("25", "Backend productions", "test@backend.com", "0766-230592", "This is a test");
    private Call testCall = new Call("Called as a test");

    public void databaseTest(CustomerManagementService service) throws InterruptedException, CustomerNotFoundException {
        System.out.println("Adding customer to database...");
        Thread.sleep(1000);
        service.newCustomer(testCustomer);
        Thread.sleep(1000);
        System.out.println("Retrieving customer from ID...");
        Thread.sleep(1000);
        Customer customer = service.findCustomerById("25");
        if(!customer.getCustomerId().equals("25")){
            System.out.println("Customer not matching");
            service.deleteCustomer(customer);
            return;
        }
        System.out.println("Customers matching");
        Thread.sleep(1000);
        System.out.println("Retrieving customer from name...");
        Thread.sleep(1000);
        List<Customer> customers = service.findCustomersByName("Backend productions");
        if(!customers.get(0).getCustomerId().equals("25")){
            System.out.println("Customer not matching");
            service.deleteCustomer(customer);
            return;
        }
        System.out.println("Customers matching");
        Customer changedCustomer = new Customer("25", "Backend productions", "test@backend.com", "0766-230592", "This is a new test");
        Thread.sleep(1000);
        System.out.println("Changing customer information...");
        Thread.sleep(1000);
        service.updateCustomer(changedCustomer);
        customer = service.findCustomerById("25");
        if(!customer.getNotes().equals("This is a new test")){
            System.out.println("Change unsuccessful");
            service.deleteCustomer(customer);
            return;
        }
        System.out.println("Change successful");
        Thread.sleep(1000);
        System.out.println("Adding call to customer...");
        service.recordCall("25", testCall);
        customer = service.getFullCustomerDetail("25");
        if(!customer.getCalls().getFirst().getNotes().equals("Called as a test")){
            System.out.println("Failed to add call");
            service.deleteCustomer(customer);
            service.purgeCalls("25");
        }
        System.out.println("Call added successfully");
        Thread.sleep(1000);
        System.out.println("Adding multiple customers...");
        service.newCustomer(customer);
        service.newCustomer(customer);
        service.newCustomer(customer);
        service.newCustomer(customer);
        service.newCustomer(customer);
        customers = service.getAllCustomers();
        if(customers.size()!=5){
            System.out.println("Customers not added");
            service.deleteCustomer(customer);
        }
        System.out.println("Customers added successfully");
        Thread.sleep(1000);
        System.out.println("All tests successful! Congratulations!");
        service.deleteCustomer(customer);
        service.purgeCalls("25");
    }
}
