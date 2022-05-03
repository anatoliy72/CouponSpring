package com.banhap.groupon.clr;

import com.banhap.groupon.beans.Client.Company;
import com.banhap.groupon.beans.Client.Customer;
import com.banhap.groupon.exceptions.GrouponGenerateException;
import com.banhap.groupon.security.ClientType;
import com.banhap.groupon.security.LoginManager;
import com.banhap.groupon.services.AdminService;
import com.banhap.groupon.services.ClientService;
import com.banhap.groupon.services.CompanyService;
import com.banhap.groupon.services.CompanyServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.swing.text.html.Option;
import java.util.Optional;

@Component
@Order(2)
public class AdminServiceTest implements CommandLineRunner {

    @Autowired
    private AdminService adminService;

    @Autowired
    private LoginManager loginManager;

    @Override
    public void run(String... args) throws Exception {

        adminService = (AdminService) loginManager.login("admin@mail.com", "admin", ClientType.ADMINISTRATOR);

        adminService.getAllCompanies().forEach(System.out::println);
        // negative test add existing company
        System.out.println("\n------------------------------ add existing company-------------------------");
        Company company1 = Company.builder().name("company1").email("company1@gmail.com").password("password1").build();
        try{
            adminService.addCompany(company1);
        }catch (GrouponGenerateException exception){
            System.out.println(exception.getMessage());
        }

        System.out.println("\n------------------------------ Update companyId-------------------------");
        Optional<Company> companyToUpdate = adminService.getCompany(1);
        try{
            companyToUpdate.get().setId(25);
            adminService.updateCompany(companyToUpdate.get());
        }catch (GrouponGenerateException exception){
            System.out.println(exception.getMessage());
        }
        System.out.println("\n------------------------------ get companies before deleting----------");
        adminService.getAllCompanies().forEach(System.out::println);
        System.out.println("\n------------------------------ delete company-------------------------");
        adminService.deleteCompany(1);
        System.out.println("\n------------------------------ get companies after deleting----------");
        adminService.getAllCompanies().forEach(System.out::println);
        System.out.println("\n------------------------------ add company-------------------------");
        adminService.addCompany(company1);
        System.out.println("\n------------------------------ get companies after add company-------");
        adminService.getAllCompanies().forEach(System.out::println);

        Customer customer1 = Customer.builder()
                .firstName("firstName1")
                .lastName("lastName1")
                .email("customer1@email.com")
                .password("password1")
                .build();
        Customer customer2 = Customer.builder()
                .firstName("firstName2")
                .lastName("lastName2")
                .email("customer2@email.com")
                .password("password2")
                .build();
        Customer customer3 = Customer.builder()
                .firstName("firstName3")
                .lastName("lastName3")
                .email("customer3@email.com")
                .password("password3")
                .build();
        Customer customer4 = Customer.builder()
                .firstName("firstName4")
                .lastName("lastName4")
                .email("customer4@email.com")
                .password("password4")
                .build();

        System.out.println("\n------------------------------ add customers-------------------------");
        adminService.addCustomer(customer1);
        adminService.addCustomer(customer2);
        adminService.addCustomer(customer3);
        adminService.addCustomer(customer4);
        System.out.println("\n------------------------------ get all customers---------------------");
        adminService.getAllCustomers().forEach(System.out::println);

        System.out.println("\n------------------------------ delete customer-----------------------");
        adminService.deleteCustomer(customer4);
        System.out.println("\n------------------------------ get all customers after delete---------");
        adminService.getAllCustomers().forEach(System.out::println);

        System.out.println("\n-----------------------------update customerId---------");
        customer1.setId(25);
        try {
            adminService.updateCustomer(customer1);
        }catch (Exception exception){
            System.out.println(exception.getMessage());
        }

        System.out.println("\n-----------------------------select customer 3-----------------");
        Optional<Customer> customerSelected = adminService.getOneCustomers(3);
        System.out.println(customerSelected);

        try {
            customerSelected.get().setFirstName("firstName3Upd");
            System.out.println("\n-------------------------update first name to firstName3Upd");
            adminService.updateCustomer(customerSelected.get());
        }catch (Exception exception){
            System.out.println(exception.getMessage());

        }finally {
            System.out.println(adminService.getOneCustomers(3));
        }

    }
}
