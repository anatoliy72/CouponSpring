import bl.*;
import com.bnhap.groupon.beans.Category.Category;
import com.bnhap.groupon.beans.Client.Company;
import com.bnhap.groupon.beans.Client.Customer;
import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Enums.CategoryEnum;
import com.bnhap.groupon.beans.Enums.ClientType;
import dao.Categories.CategoryDAO;
import dao.Categories.CategoryDAOImp;
import dao.Categories.CategoryGeneralException;
import dao.Companies.CompanyGeneralException;
import dao.Companies.CompanyNotFoundException;
import dao.Coupon.CouponAmountZeroException;
import dao.Coupon.CouponDuplicateException;
import dao.Coupon.CouponExpiredException;
import dao.Coupon.CouponGeneralException;
import dao.Customers.CustomerDuplicateException;
import dao.Customers.CustomerGeneralException;
import dao.Customers.CustomerNotFoundExcepton;
import db.DatabaseManager;
import jobs.CouponExpirationDailyJob;
import utils.ArtPrinting;

import java.time.LocalDate;
import java.util.ArrayList;

public class Test {
    private static String errorStr = "!!!!!!!!!!ERROR!!!!!!!!!!! ";

    private static Category categoryFood = new Category(1, CategoryEnum.FOOD.name());
    private static Category categoryELECTRICITY = new Category(2, CategoryEnum.ELECTRICITY.name());
    private static Category categoryRESTAURANTS = new Category(3, CategoryEnum.RESTAURANTS.name());
    private static Category categoryVACATIONS = new Category(4, CategoryEnum.VACATIONS.name());

    public static void main(String[] args) {

        ArtPrinting artPrinting = new ArtPrinting();
        artPrinting.printWord("GROUPON");

        CouponExpirationDailyJob couponExpirationDailyJob = new CouponExpirationDailyJob();
        DatabaseManager dbm = new DatabaseManager();

        try {

            System.out.println("\n------------------------------ create database -------------------------------------");
            dbm.databaseStrategy();
            AdministratorTest();
            CompanyCouponTest();
            new Thread(couponExpirationDailyJob).start();
            CustomerTest();
            DeleteTest();

        } catch (Exception e) {
            System.out.println(errorStr + e.getMessage());
        } finally {
            couponExpirationDailyJob.stop();
        }

    }

    private static void AdministratorTest() throws InvalidRegisrationDataException, CompanyGeneralException,
            CompanyNotFoundException, CustomerGeneralException, CustomerDuplicateException,
            CustomerNotFoundExcepton {

        System.out.println("\n------------------------------ AdministratorTest-start---------------------------------");

        System.out.println("\n------------------------------ create admin facade----------------------------------");
        AdminFacade adminFacade = (AdminFacade) LoginManager.getInstance().login("admin@admin.com", "admin", ClientType.ADMINISTRATOR);

        Company company1 = new Company("company1", "company1@mail.com", "password1", null);
        Company company2 = new Company("company2", "company2@mail.com", "password2", null);
        Company company3 = new Company("company3", "company3@mail.com", "password", null);

        System.out.println("\nTest1 - adding companies ------------------------------------");
        // add company
        adminFacade.addCompany(company1);
        adminFacade.addCompany(company2);
        adminFacade.addCompany(company3);


        System.out.println("\n------------------------------ add duplicate company = error!-------------------------");
        // duplicate company
        try {
            adminFacade.addCompany(company1);
        } catch (CompanyGeneralException e) {
            System.out.println(errorStr + e.getMessage());
            System.out.println("------------------------------ changing name-------------------------");
            Company companyToUpdate = adminFacade.getAllCompanies()
                    .stream()
                    .filter(company -> company.getName().equals("company1"))
                    .findFirst()
                    .orElseThrow(() -> new CompanyNotFoundException(String.format("Company by name %s is not found", "company3")));
            companyToUpdate.setName("nameUpdated");
            System.out.println("\n------------------------------ add duplicate company = error------------------------");
            try {
                adminFacade.addCompany(companyToUpdate);
            } catch (CompanyGeneralException ex1) {
                System.out.println(errorStr + ex1.getMessage());
            }
        } catch (Exception e) {
            System.out.println(errorStr + e.getMessage());
        }
        System.out.println("\n------------------------catch exception on update not existing company -----------------");
        try {
            Company companyToUpdate = adminFacade.getAllCompanies()
                    .stream()
                    .filter(company -> company.getName().equals("company4"))
                    .findFirst()
                    .orElseThrow(() -> new CompanyNotFoundException(String.format("Company by name %s is not found", "company4")));
        } catch (CompanyNotFoundException ex) {
            System.out.println(errorStr + ex.getMessage());
        }

        System.out.println("\n------------------------------ try to update company passwords----------------------");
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
            System.out.println(errorStr + e.getMessage());
        }

        System.out.println("\n------------------------------ delete company 3 ---------------------------------------");
        adminFacade.deleteCompany(companyToUpdate.getId());
        System.out.println("\n------------------------------ add company 3 ---------------------------------------");
        company3.setPassword(company3.getPassword() + "3");
        adminFacade.addCompany(company3);

        System.out.println("\n------------------------------ add customers ---------------------------------------");
        Customer customer1 = new Customer("firstName1", "lastName1", "email1@email.com", "pass1", new ArrayList<>());
        Customer customer2 = new Customer("firstName2", "lastName2", "email2@email.com", "pass2", new ArrayList<>());
        Customer customer3 = new Customer("firstName3", "lastName3", "email3@email.com", "pass3", new ArrayList<>());
        Customer customer4 = new Customer("firstName4", "lastName4", "email4@email.com", "pass4", new ArrayList<>());

        adminFacade.addCustomer(customer1);
        adminFacade.addCustomer(customer2);
        adminFacade.addCustomer(customer3);

        System.out.println("\n------------------------------ add customer with duplicate emails - error!--------------");
        // duplicate email customer insert
        try {
            adminFacade.addCustomer(customer1);
        } catch (CustomerDuplicateException e) {
            System.out.println(errorStr + e.getMessage());
        } catch (CustomerGeneralException e) {
            System.out.println(errorStr + e.getMessage());
        }

        System.out.println("\n------------------------------ delete a customer 4 --------------------------");

        adminFacade.addCustomer(customer4);

        // fetch customer for update
        Customer customerToUpdate = adminFacade.getAllCustomers()
                .stream()
                .filter(customer -> customer.getFirstName().equals("firstName4"))
                .findFirst()
                .orElseThrow(() -> new CustomerNotFoundExcepton(String.format("Customer by name %s is not found", "firstName4")));

        adminFacade.deleteCustomer(customerToUpdate);

        adminFacade.addCustomer(customer4);

        System.out.println("\n------------------------------ get all customers -----------------------------");
        adminFacade.getAllCustomers().forEach(System.out::println);
        //select one customer
        Customer customerToSelect = adminFacade.getAllCustomers()
                .stream()
                .filter(customer -> customer.getFirstName().equals("firstName4"))
                .findFirst()
                .orElseThrow(() -> new CustomerNotFoundExcepton(String.format("Customer by name %s is not found", "firstName4")));

        System.out.println("\n------------------------------ get customer by name - firstName4----------------");

        adminFacade.getOneCustomers(customerToSelect.getId());
    }

    private static void CompanyCouponTest() throws CompanyGeneralException, CompanyNotFoundException, InvalidRegisrationDataException, CouponDuplicateException, CustomerGeneralException, CustomerNotFoundExcepton, CouponGeneralException, CategoryGeneralException {
        System.out.println("\n------------------------------ CompanyCouponTest-start---------------------------------");
        System.out.println("\n------------------------------ create company facade - error-----------------------------");
        try {
            CompanyFacade companyFoodFacade = (CompanyFacade) LoginManager.getInstance().login("companyNotFound@mail.com", "passwordNotFound", ClientType.COMPANY);
        } catch (InvalidRegisrationDataException e) {
            System.out.println(errorStr + e.getMessage());
        } catch (CustomerGeneralException e1) {
            System.out.println(errorStr + e1.getMessage());
        } catch (CustomerNotFoundExcepton e2) {
            System.out.println(errorStr + e2.getMessage());
        }

        System.out.println("\n------------------------------ add categories --------------------------------------------");
        CategoryDAO categoryDAO = new CategoryDAOImp();
        for (CategoryEnum category : CategoryEnum.values()) {
            categoryDAO.addCategory(category.name());
        }
        System.out.println("------------------------------select Categories Id   ---------------------------------");
        int categoryFoodId = categoryDAO.getCategoryId(CategoryEnum.FOOD.name());
        int categoryRestaurantsId = categoryDAO.getCategoryId(CategoryEnum.RESTAURANTS.name());
        int categoryVacationsId = categoryDAO.getCategoryId(CategoryEnum.VACATIONS.name());
        int categoryElectricityId = categoryDAO.getCategoryId(CategoryEnum.ELECTRICITY.name());

        System.out.println("\n------------------------------ create company facade -------------------------------------");
        CompanyFacade company1Facade = (CompanyFacade) LoginManager.getInstance().login("company1@mail.com", "password1", ClientType.COMPANY);

        System.out.println("\n----------------------------- get company details according facade companyId -------------");
        company1Facade.getCompanyDetails();
        int companyId = company1Facade.getCompanyId();

        System.out.println("\n----------------------------- add company coupons ----------------------------------------");
        Coupon foodCoupon = new Coupon(companyId, categoryFoodId, "foodCoupon", "foodCoupon",
                LocalDate.now(), LocalDate.ofYearDay(2023, 25),
                3, 25, "image");
        Coupon restaurantCoupon = new Coupon(companyId, categoryRestaurantsId, "restaurantCoupon", "restaurantCoupon",
                LocalDate.now(), LocalDate.ofYearDay(2023, 1), 1, 80, "image");
        Coupon foodExpiredCoupon = new Coupon(companyId, categoryFoodId, "foodExpiredCoupon", "foodExpiredCoupon",
                LocalDate.now(), LocalDate.ofYearDay(2021, 25),
                5, 100, "image");

        company1Facade.addCoupon(foodCoupon);
        company1Facade.addCoupon(restaurantCoupon);
        company1Facade.addCoupon(foodExpiredCoupon);


        System.out.println("\n----------------------------- add existing coupon-error!---------------------------------");
        try {
            company1Facade.addCoupon(foodCoupon);
        } catch (CouponDuplicateException e) {
            System.out.println(errorStr + e.getMessage());
        }

        System.out.println("\n----------------------------- listing all coupons by company id---------------------------");
        // list coupons by companyId
        company1Facade.getCompanyCoupons().forEach(System.out::println);
        System.out.println("----------------------------- listing all coupons according price-------------------------");
        company1Facade.getCompanyCoupons(50).forEach(System.out::println);

        System.out.println("\n------------------------------ create company facade 2------------------------------------");
        CompanyFacade company2Facade = (CompanyFacade) LoginManager.getInstance().login("company2@mail.com", "password2", ClientType.COMPANY);
        company1Facade.getCompanyDetails();

        int company2Id = company2Facade.getCompanyId();

        Coupon electricityCoupon = new Coupon(company2Id, categoryElectricityId, "electricityCoupon", "electricityCoupon", LocalDate.now(), LocalDate.ofYearDay(2023, 1), 3, 25, "image");
        Coupon vacationCoupon = new Coupon(company2Id, categoryVacationsId, "vacationCoupon", "vacationCoupon", LocalDate.now(), LocalDate.ofYearDay(2023, 1), 1, 50, "image");
        Coupon vacationZeroCoupon = new Coupon(company2Id, categoryVacationsId, "vacationZeroCoupon", "vacationZeroCoupon", LocalDate.now(), LocalDate.ofYearDay(2023, 1), 0, 50, "image");
        Coupon foodCoupon1 = new Coupon(company2Id, categoryFoodId, "foodCoupon", "foodCoupon",
                LocalDate.now(), LocalDate.ofYearDay(2023, 25),
                2, 25, "image");

        company2Facade.addCoupon(electricityCoupon);
        company2Facade.addCoupon(vacationCoupon);
        company2Facade.addCoupon(vacationZeroCoupon);

        System.out.println("----------------------------- List of all coupons by vacation category--------------------");
        company2Facade.getCompanyCoupons(CategoryEnum.VACATIONS).forEach(System.out::println);

        System.out.println("\n----------------------------- Add a coupon with the same name of another company-------");
        company2Facade.addCoupon(foodCoupon1);
        // list coupons by companyId
        System.out.println("Coupon list: ");
        company2Facade.getCompanyCoupons().forEach(System.out::println);

        System.out.println("\n----------------------------- deleting coupon -------------------------------------------");
        Coupon foodCouponToDelete = new Coupon(company2Id, categoryFoodId, "foodCouponToDelete", "foodCoupon",
                LocalDate.now(), LocalDate.ofYearDay(2023, 1), 30, 50, "image");
        company1Facade.addCoupon(foodCouponToDelete);
        Coupon couponForDeleting = company2Facade.getCompanyCoupons().stream()
                .filter(coupon -> coupon.getTitle().equals("foodCouponToDelete"))
                .findFirst().orElseThrow(() -> new CompanyNotFoundException(String.format("Coupon by name %s is not found", "foodCouponToDelete")));
        company2Facade.deleteCoupon(couponForDeleting.getId());
    }

    private static void CustomerTest() throws InvalidRegisrationDataException, CompanyGeneralException, CustomerGeneralException, CustomerNotFoundExcepton, CompanyNotFoundException, CategoryGeneralException {
        System.out.println("\n------------------------------ CustomerTest start---------------------------------------");
        CompanyFacade company1Facade = (CompanyFacade) LoginManager.getInstance().login("company1@mail.com", "password1", ClientType.COMPANY);
        CompanyFacade company2Facade = (CompanyFacade) LoginManager.getInstance().login("company2@mail.com", "password2", ClientType.COMPANY);

        System.out.println("\n------------------------------ create customer facade - error-----------------------------");
        try {
            CustomerFacade customerNotExistingFacade = (CustomerFacade) LoginManager.getInstance().login("emailNotExist@email.com", "passNotExists", ClientType.CUSTOMER);
        } catch (InvalidRegisrationDataException e) {
            System.out.println(errorStr + e.getMessage());
        }

        System.out.println("\n------------------------------ create customer facade----------------------------------");
        CustomerFacade customer1Facade = (CustomerFacade) LoginManager.getInstance().login("email1@email.com", "pass1", ClientType.CUSTOMER);

        System.out.println("\n------------------------------ purchasing coupons ---------------------------------------");
        PurchasingCoupons(company1Facade, customer1Facade);
        PurchasingCoupons(company2Facade, customer1Facade);

        System.out.println("\n------------------------------ purchase already existing coupon-------------------------");
        Coupon foodCoupon = company1Facade.getCompanyCoupons().stream()
                .filter(coupon -> coupon.getTitle().equals("foodCoupon"))
                .findFirst().orElseThrow(() -> new CompanyNotFoundException(String.format("Coupon by title %s is not found", "foodCoupon")));
        try {
            customer1Facade.purchaseCoupon(foodCoupon);
        } catch (CouponDuplicateException ex) {
            System.out.println(errorStr + ex.getMessage());
        } catch (CouponGeneralException e) {
            System.out.println(errorStr + e.getMessage());
        } catch (CouponAmountZeroException e) {
            System.out.println(errorStr + e.getMessage());
        } catch (CouponExpiredException e) {
            System.out.println(errorStr + e.getMessage());
        }
        System.out.println("\n-----------------------------receiving customer1 details -----------------------------");
        System.out.println(String.format("Customer %d details:", customer1Facade.getCustomerId()));
        System.out.println(customer1Facade.getCustomerDetails().toString());
        System.out.println("Coupon Purchase History:");
        customer1Facade.getCustomerDetails().getCouponList().forEach(System.out::println);
        System.out.println("\n------------------------------ History buying coupons by price-------------------------");
        customer1Facade.getCustomerCoupon(50).forEach(System.out::println);
        System.out.println("\n------------------------------ History buying coupons by FOOD--------------------------");
        customer1Facade.getCustomerCoupon(CategoryEnum.FOOD).forEach(System.out::println);
        System.out.println("\n------------------------------ History buying coupons by RESTAURANTS--------------------");
        customer1Facade.getCustomerCoupon(CategoryEnum.RESTAURANTS).forEach(System.out::println);

        System.out.println("\n------------------------------ purchasing coupons by customer 2--------------------------");
        CustomerFacade customer2Facade = (CustomerFacade) LoginManager.getInstance().login("email2@email.com", "pass2", ClientType.CUSTOMER);
        PurchasingCoupons(company1Facade, customer2Facade);
        PurchasingCoupons(company2Facade, customer2Facade);
        System.out.println("\n------------------------------ receiving customer2 details -----------------------------");
        System.out.println(String.format("Customer %d details:", customer2Facade.getCustomerId()));
        System.out.println(customer2Facade.getCustomerDetails().toString());
        System.out.println("Coupon Purchase History:");
        customer2Facade.getCustomerDetails().getCouponList().forEach(System.out::println);
        System.out.println("\n------------------------------ History buying coupons by price--------------------------");
        customer2Facade.getCustomerCoupon(50).forEach(System.out::println);
        System.out.println("\n------------------------------ History buying coupons by category vacations-------------");
        customer2Facade.getCustomerCoupon(CategoryEnum.VACATIONS).forEach(System.out::println);
        System.out.println("\n------------------------------ History buying coupons by category electricity-----------");
        customer2Facade.getCustomerCoupon(CategoryEnum.ELECTRICITY).forEach(System.out::println);
        System.out.println("\n------------------------------ History buying coupons by category FOOD------------------");
        customer2Facade.getCustomerCoupon(CategoryEnum.FOOD).forEach(System.out::println);

    }

    private static void DeleteTest() throws CustomerGeneralException, CustomerNotFoundExcepton, CompanyGeneralException, InvalidRegisrationDataException {
        System.out.println("\n------------------------------ DeleteTest ------------------- --------------------------");
        AdminFacade adminFacade = (AdminFacade) LoginManager.getInstance().login("admin@admin.com", "admin", ClientType.ADMINISTRATOR);
        CustomerFacade customer1Facade = (CustomerFacade) LoginManager.getInstance().login("email1@email.com", "pass1", ClientType.CUSTOMER);
        CustomerFacade customer2Facade = (CustomerFacade) LoginManager.getInstance().login("email1@email.com", "pass1", ClientType.CUSTOMER);
        CompanyFacade company1Facade = (CompanyFacade) LoginManager.getInstance().login("company1@mail.com", "password1", ClientType.COMPANY);
        CompanyFacade company2Facade = (CompanyFacade) LoginManager.getInstance().login("company2@mail.com", "password2", ClientType.COMPANY);

        int couponId = customer1Facade.getCustomerDetails().getCouponList().stream().findFirst().orElseThrow().getId();

        System.out.println("\n------------------------------ coupon deleting --------------------------");
        try {
            System.out.println("Deleting coupon:  " + couponId);
            company2Facade.deleteCoupon(couponId);
            System.out.println(String.format("couponID %d successfully deleted", couponId));
        } catch (CouponGeneralException e) {
            System.out.println(errorStr + e.getMessage());
        }
        System.out.println("\n------------------------------ delete a customer 2-----------------------");
        try {
            System.out.println(customer2Facade.getCustomerDetails().toString());
            System.out.println("History buying coupons by customer2");
            customer2Facade.getCustomerDetails().getCouponList().forEach(System.out::println);
            adminFacade.deleteCustomer(customer2Facade.getCustomerDetails());

        } catch (CustomerGeneralException e) {
            System.out.println(errorStr + e.getMessage());
        }
        System.out.println("\n------------------------------ delete company1-----------------------");
        adminFacade.deleteCompany(company1Facade.getCompanyId());
    }

    private static void PurchasingCoupons(CompanyFacade companyFacade, CustomerFacade customerFacade) throws CompanyGeneralException {
        for (Coupon coupon : companyFacade.getCompanyCoupons()) {
            System.out.println(String.format("\nCustomerId %d wants to purchase a coupon:", customerFacade.getCustomerId()));
            System.out.println(coupon.toString());
            try {
                customerFacade.purchaseCoupon(coupon);
                System.out.println("Coupon purchased! ");
            } catch (CouponDuplicateException ex) {
                System.out.println(errorStr + ex.getMessage());
            } catch (CouponAmountZeroException exZero) {
                System.out.println(errorStr + exZero.getMessage());
            } catch (CouponExpiredException expiredException) {
                System.out.println(errorStr + expiredException.getMessage());
            } catch (CouponGeneralException e) {
                System.out.println(errorStr + e.getMessage());
            }
        }
    }
}
