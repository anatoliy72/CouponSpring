import bl.*;
import com.bnhap.groupon.beans.Category.Category;
import com.bnhap.groupon.beans.Client.Company;
import com.bnhap.groupon.beans.Client.Customer;
import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Enums.CategoryEnum;
import com.bnhap.groupon.beans.Enums.ClientType;
import dao.Companies.CompanyGeneralException;
import dao.Companies.CompanyNotFoundException;
import dao.Coupon.CouponDuplicateException;
import dao.Coupon.CouponNotFoundException;
import dao.Customers.CustomerDuplicateException;
import dao.Customers.CustomerGeneralException;
import dao.Customers.CustomerNotFoundExcepton;
import db.DatabaseManager;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) throws SQLException, InterruptedException, CompanyGeneralException, CompanyNotFoundException, CouponNotFoundException, CustomerGeneralException, CustomerDuplicateException, InvalidRegisrationDataException, CustomerNotFoundExcepton, CouponDuplicateException {

        //AdministratorTest();
        //CompanyCouponTest();
        try {
            CustomerFacade customerNotExistingFacade = (CustomerFacade) LoginManager.getInstance().login("emailNotExist@email.com", "passNotExists", ClientType.CUSTOMER);
        }catch (InvalidRegisrationDataException e){
            System.out.println(e.getMessage());
        }
        CustomerFacade customer1Facade = (CustomerFacade) LoginManager.getInstance().login("email1@email.com", "pass1", ClientType.CUSTOMER);

    }

    private static void CompanyCouponTest() throws SQLException, CompanyGeneralException, CompanyNotFoundException, CouponNotFoundException, InterruptedException, InvalidRegisrationDataException, CouponDuplicateException, CustomerGeneralException, CustomerNotFoundExcepton {
        try{
            CompanyFacade companyFoodFacade = (CompanyFacade) LoginManager.getInstance().login("companyNotFound@mail.com", "passwordNotFound", ClientType.COMPANY);
        }catch (InvalidRegisrationDataException e){
            System.out.println(e.getMessage());
        } catch (CustomerGeneralException e) {
            e.printStackTrace();
        } catch (CustomerNotFoundExcepton e) {
            e.printStackTrace();
        }
        // company test
        CompanyFacade company1Facade = (CompanyFacade) LoginManager.getInstance().login("company1@mail.com", "password1", ClientType.COMPANY);
        System.out.println(String.format("Company details %s : ", company1Facade.getCompanyDetails().toString()));
        // test add company coupons
        Category categoryFood = new Category(1, CategoryEnum.FOOD.name());
        Category categoryRESTAURANTS = new Category(3, CategoryEnum.RESTAURANTS.name());
        int companyId = company1Facade.getCompanyId();
        Coupon foodCoupon1 = new Coupon(companyId, categoryFood.getId(), "foodCoupon1", "foodCoupon1", LocalDate.now(), LocalDate.ofYearDay(2023, 25), 15, 25, "image");
        Coupon foodCoupon2 = new Coupon(companyId, categoryFood.getId(), "foodCoupon2", "foodCoupon2", LocalDate.now(), LocalDate.ofYearDay(2023, 100), 30, 50, "image");
        Coupon foodCoupon6 = new Coupon(companyId, categoryRESTAURANTS.getId(), "restaurantCoupon6", "restaurantCoupon6", LocalDate.now(), LocalDate.ofYearDay(2023, 1), 30, 80, "image");
        company1Facade.addCoupon(foodCoupon1);
        company1Facade.addCoupon(foodCoupon2);

        // deleting coupon
        Coupon foodCoupon3 = new Coupon(companyId, categoryFood.getId(), "foodCoupon3", "foodCoupon3", LocalDate.now(), LocalDate.ofYearDay(2023, 1), 30, 50, "image");
        company1Facade.addCoupon(foodCoupon3);

        Coupon foodCouponDelete = company1Facade.getCompanyCoupons().stream()
                .filter(coupon -> coupon.getTitle().equals("foodCoupon3"))
                .findFirst().orElseThrow(() ->new CompanyNotFoundException(String.format("Coupon by name %s is not found", "foodCoupon3")));
        company1Facade.deleteCoupon(foodCouponDelete.getId());

        // try to add existing coupon
        try{
            company1Facade.addCoupon(foodCoupon1);
        }catch (CouponDuplicateException e){
            System.out.println(e.getMessage());
        }
        // list coupons by companyId
        company1Facade.getCompanyCoupons().forEach(System.out::println);
        // list coupons by price
        company1Facade.getCompanyCoupons(50).forEach(System.out::println);

        CompanyFacade company2Facade = (CompanyFacade) LoginManager.getInstance().login("company2@mail.com", "password2", ClientType.COMPANY);
        System.out.println(String.format("Company details %s : ", company2Facade.getCompanyDetails().toString()));
        companyId = company2Facade.getCompanyId();
        Category categoryELECTRICITY = new Category(2, CategoryEnum.ELECTRICITY.name());
        Coupon electricityCoupon3 = new Coupon(companyId, categoryELECTRICITY.getId(), "electricityCoupon3", "electricityCoupon3", LocalDate.now(), LocalDate.ofYearDay(2023, 1), 15, 25, "image");
        Coupon electricityCoupon4 = new Coupon(companyId, categoryELECTRICITY.getId(), "electricityCoupon4", "electricityCoupon4", LocalDate.now(), LocalDate.ofYearDay(2023, 1), 30, 50, "image");
        Coupon foodCouponPagTokef = new Coupon(companyId, categoryFood.getId(), "foodCoupon1", "foodCoupon1", LocalDate.ofYearDay(2020, 1), LocalDate.ofYearDay(2021, 1), 25,  50, "image");
        company2Facade.addCoupon(electricityCoupon3);
        company2Facade.addCoupon(electricityCoupon4);
        // add coupon from another company
        company2Facade.addCoupon(foodCouponPagTokef);
        // list coupons by companyId
        company2Facade.getCompanyCoupons().forEach(System.out::println);
        // list coupons by price
        company2Facade.getCompanyCoupons(25).forEach(System.out::println);
        //Category categoryVACATIONS = new Category(4, CategoryEnum.VACATIONS.name());
    }

    private static void AdministratorTest() throws InterruptedException, SQLException, InvalidRegisrationDataException, CompanyGeneralException, CompanyNotFoundException, CouponNotFoundException, CustomerGeneralException, CustomerDuplicateException, CustomerNotFoundExcepton {
        DatabaseManager dbm = new DatabaseManager();
        dbm.databaseStrategy();

        AdminFacade adminFacade = (AdminFacade) LoginManager.getInstance().login("admin@admin.com", "admin", ClientType.ADMINISTRATOR);
        Company company1 = new Company("company1", "company1@mail.com", "password1", null);
        // add company
        adminFacade.addCompany(company1);
        // duplicate company
        try {
            adminFacade.addCompany(company1);
        } catch (CompanyGeneralException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        Company company2 = new Company("company2", "company2@mail.com", "password2", null);
        Company company3 = new Company("company3", "company3@mail.com", "password3", null);
        Company company4 = new Company("company4", "company4@mail.com", "password4", null);
        adminFacade.addCompany(company2);
        adminFacade.addCompany(company3);
        adminFacade.addCompany(company4);

        // Update company3
        Company companyToUpdate = adminFacade.getAllCompanies()
                .stream()
                .filter(company -> company.getName().equals("company3"))
                .findFirst()
                .orElseThrow(() -> new CompanyNotFoundException(String.format("Company by name %s is not found", "company3")));
        // print before
        System.out.println("before update -> " + companyToUpdate.toString());

        // update company password
        companyToUpdate.setPassword(companyToUpdate.getPassword() + "1");
        try {
            adminFacade.updateCompany(companyToUpdate);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("after update -> " + companyToUpdate.toString());

        adminFacade.deleteCompany(companyToUpdate.getId());

        adminFacade.addCompany(company3);

        // TEST customers
        // add customers
        Customer customer1 = new Customer("firstName1", "lastName1", "email1@email.com", "pass1", new ArrayList<>());
        Customer customer2 = new Customer("firstName2", "lastName2", "email2@email.com", "pass2", new ArrayList<>());
        Customer customer3 = new Customer("firstName3", "lastName3", "email3@email.com", "pass3", new ArrayList<>());

        // duplicate email customer insert
        try {
            adminFacade.addCustomer(customer1);
        } catch (CustomerDuplicateException e) {
            System.out.println(e.getMessage());
        } catch (CustomerGeneralException e) {
            System.out.println(e.getMessage());
        }

        adminFacade.addCustomer(customer2);
        adminFacade.addCustomer(customer3);

        // delete customer
        Customer customer4 = new Customer("firstName4", "lastName4", "email4@email.com", "pass4", new ArrayList<>());
        adminFacade.addCustomer(customer4);
        // fetch company 3 for update
        Customer customerToUpdate = adminFacade.getAllCustomers()
                .stream()
                .filter(customer -> customer.getFirstName().equals("firstName4"))
                .findFirst()
                .orElseThrow(() -> new CustomerNotFoundExcepton(String.format("Customer by name %s is not found", "firstName4")));
        adminFacade.deleteCustomer(customerToUpdate);
        adminFacade.getAllCustomers().forEach(System.out::println);

        //select one customer
        Customer customerToSelect = adminFacade.getAllCustomers()
                .stream()
                .filter(customer -> customer.getFirstName().equals("firstName1"))
                .findFirst()
                .orElseThrow(() -> new CustomerNotFoundExcepton(String.format("Customer by name %s is not found", "firstName4")));

        Customer customerOne = adminFacade.getOneCustomers(customerToSelect.getId());
        System.out.println(customerOne.toString());
    }
}
