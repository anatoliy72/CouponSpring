import bl.*;
import com.bnhap.groupon.beans.Category.Category;
import com.bnhap.groupon.beans.Client.Company;
import com.bnhap.groupon.beans.Client.Customer;
import com.bnhap.groupon.beans.Coupon.Coupon;
import com.bnhap.groupon.beans.Enums.CategoryEnum;
import com.bnhap.groupon.beans.Enums.ClientType;
import dao.Categories.CategoryDAO;
import dao.Categories.CategoryDAOImp;
import dao.Companies.CompaniesDaoImp;
import dao.Companies.CompanyGeneralException;
import dao.Companies.CompanyNotFoundException;
import dao.Coupon.CouponDAO;
import dao.Coupon.CouponDAOImp;
import dao.Coupon.CouponNotFoundException;
import dao.CustomerCoupon.CustomerCouponDAOImp;
import dao.Customers.*;
import db.DatabaseManager;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TestGroupon {

    public static void main(String[] args) throws SQLException, InterruptedException, CouponNotFoundException, CustomerDuplicateException, CustomerNotFoundExcepton, CompanyNotFoundException, InvalidRegisrationDataException, CompanyGeneralException, CustomerGeneralException {
        //DatabaseManager dbm = new DatabaseManager();
        //dbm.databaseStrategy();
        //CategoryDaoTest();
        //CouponDAOTest();
        //CompanyDaoTest();
        //CustomerDaoTest();
        //adminFacadeCompanyTest();
        companyFacadeTest();
    }

    private static void companyFacadeTest() throws InvalidRegisrationDataException, CompanyGeneralException, CompanyNotFoundException, SQLException, CouponNotFoundException, InterruptedException, CustomerGeneralException, CustomerNotFoundExcepton {

        CompanyFacade companyFacade = (CompanyFacade) LoginManager.getInstance().login("company2@mail.com", "password2", ClientType.COMPANY);



    }

    private static void adminFacadeCustomerTest() throws InvalidRegisrationDataException, CompanyGeneralException, CompanyNotFoundException, SQLException, CouponNotFoundException, InterruptedException, CustomerGeneralException, CustomerDuplicateException, CustomerNotFoundExcepton {

        AdminFacade adminFacade = (AdminFacade) LoginManager.getInstance().login("admin@admin.com", "admin", ClientType.ADMINISTRATOR);

//        Customer customer1 = new Customer("firstName1", "lastName1", "email1@email.com", "pass1", new ArrayList<>());
//        Customer customer2 = new Customer("firstName2", "lastName2", "email2@email.com", "pass2", new ArrayList<>());
//        Customer customer3 = new Customer("firstName3", "lastName3", "email3@email.com", "pass3", new ArrayList<>());
//
//        //
//        try {
//            adminFacade.addCustomer(customer1);
//
//        } catch (CustomerDuplicateException e) {
//            System.out.println(e.getMessage());
//        }
//        adminFacade.addCustomer(customer2);
//        adminFacade.addCustomer(customer3);
//
//        // delete customer
//        Customer customer4 = new Customer("firstName4", "lastName4", "email4@email.com", "pass4", new ArrayList<>());
//        adminFacade.addCustomer(customer4);
//        // fetch company 3 for update
//        Customer customerToUpdate = adminFacade.getAllCustomers()
//                .stream()
//                .filter(customer -> customer.getFirstName().equals("firstName4"))
//                .findFirst()
//                .orElseThrow(() -> new CustomerNotFoundExcepton(String.format("Customer by name %s is not found", "firstName4")));
//        adminFacade.deleteCustomer(customerToUpdate);
//        adminFacade.getAllCustomers().forEach(System.out::println);

        //select one customer by id
        Customer customerToSelect = adminFacade.getAllCustomers()
                .stream()
                .filter(customer -> customer.getFirstName().equals("firstName1"))
                .findFirst()
                .orElseThrow(() -> new CustomerNotFoundExcepton(String.format("Customer by name %s is not found", "firstName4")));

        Customer customerOne = adminFacade.getOneCustomers(customerToSelect.getId());
        System.out.println(customerOne.toString());


    }

    //tested
    public static void CategoryDaoTest() throws SQLException, InterruptedException {

        CategoryDAO categoryDAO = new CategoryDAOImp();

        for (CategoryEnum category : CategoryEnum.values()) {
            categoryDAO.addCategory(category.name());
        }

        int categoryId = categoryDAO.getCategory(CategoryEnum.FOOD.name());
        System.out.println(String.format("idCategory %d  for %s categoryName", categoryId, CategoryEnum.FOOD.name()));
    }

    // tested
    public static void CouponDAOTest() throws SQLException, InterruptedException, CouponNotFoundException {
        CouponDAO couponDAO = new CouponDAOImp();
        CustomerCouponDAOImp customerCouponDAOImp = new CustomerCouponDAOImp();
        Category categoryFood = new Category(1, CategoryEnum.FOOD.name());
        Category categoryELECTRICITY = new Category(2, CategoryEnum.ELECTRICITY.name());
        Category categoryRESTAURANTS = new Category(3, CategoryEnum.RESTAURANTS.name());
        Category categoryVACATIONS = new Category(4, CategoryEnum.VACATIONS.name());


        Coupon coupon = new Coupon(1, categoryFood.getId(), "foodCoupon", "description", LocalDate.now(), LocalDate.now(), 15, 25, "image");
        couponDAO.addCoupon(coupon);
        int lastCouponId = couponDAO.getLastCouponId();
        couponDAO.addCouponPurchase(1, lastCouponId);

        for (Coupon c : couponDAO.getAllCouponByCompanyId(1)) {
            c.setAmount(25);
            couponDAO.updateCoupon(c);
        }

        for (Coupon c : couponDAO.getAllCouponByCustomerId(1)) {
            c.setAmount(35);
            couponDAO.updateCoupon(c);
        }

        for (Coupon c : couponDAO.getAllCouponByCustomerId(1)) {
            System.out.printf("Deleting customer_coupon by customerId: " + 1 + " couponId: " + c.getId());
            couponDAO.deleteCouponPurchase(1, c.getId());
            System.out.printf("Deleting coupon by couponId: " + c.getId());
            couponDAO.deleteCoupon(c.getId());
        }

        Coupon lastCoupon = couponDAO.getOneCoupon(1);
        System.out.printf(lastCoupon.toString());
    }

    // tested
    public static void CompanyDaoTest() throws SQLException, InterruptedException, CompanyNotFoundException, CompanyGeneralException, CouponNotFoundException {

        CompaniesDaoImp companiesDaoImp = new CompaniesDaoImp();
        Company company1 = new Company("company1", "company@mail.com", "password", null);
        companiesDaoImp.addCompany(company1);
        List<Company> companyList = companiesDaoImp.getAllCompanies();
        int lastCompanyId = companiesDaoImp.getLastCompanyId();
        System.out.println(lastCompanyId);
        Company lastAddedCompany = companiesDaoImp.getOneCompany(lastCompanyId);
        System.out.println(lastAddedCompany.toString());

        if (companiesDaoImp.isCompanyExists("company@mail.com", "password")) {
            System.out.printf("true");
            lastAddedCompany.setEmail(lastAddedCompany.getEmail() + lastAddedCompany.getId());
            companiesDaoImp.updateCompany(lastAddedCompany);

        } else System.out.printf("false");

        lastAddedCompany.setPassword("password" + lastAddedCompany.getId());
        companiesDaoImp.updateCompany(lastAddedCompany);
        if (companiesDaoImp.isCompanyExistsByName(lastAddedCompany.getName())) {
            lastAddedCompany.setName(lastAddedCompany.getName() + lastAddedCompany.getId());
        }

        companiesDaoImp.deleteCompany(lastAddedCompany.getId());
    }

    // tested
    public static void CustomerDaoTest() throws SQLException, CustomerDuplicateException, InterruptedException, CustomerNotFoundExcepton, CustomerGeneralException {
        int i = 0;
        String firstName = "Iam";
        String lastName = "Newborn";
        String email = "";
        String pass = "";
        ArrayList<Coupon> couponList = new ArrayList<>();
        CustomersDAO customersDAO = new CustomersDAOImp();
        for (Customer c : customersDAO.getAllCustomer()) {
            String tempname = firstName + c.getId();
            c.setFirstName(tempname);
            c.setEmail(tempname + "@" + "gmail.com");
            c.setPassword(tempname);
            customersDAO.updateCustomer(c);
        }

        Customer customer1 = new Customer(firstName, lastName, email, pass, couponList);


        if (customersDAO.isCustomersExists(email, pass)) {
            System.out.println(String.format("Customer by email %s and password %s are exists", email, pass));
        } else customersDAO.addCustomer(customer1);
        int lastCustomerId = customersDAO.getLastCustomerId();

        Customer lastCustomer = customersDAO.getOneCustomer(lastCustomerId);
        customersDAO.deleteCustomer(lastCustomer);
        System.out.println("All of customers -");
        customersDAO.getAllCustomer().forEach(System.out::println);
        customersDAO.deleteCustomer(customersDAO.getOneCustomer(lastCustomerId));
    }

}
