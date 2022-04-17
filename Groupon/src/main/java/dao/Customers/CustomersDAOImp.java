package dao.Customers;

import com.bnhap.groupon.beans.Client.Customer;
import dao.Companies.CompanyNotFoundException;
import dao.Coupon.CouponDAO;
import dao.Coupon.CouponDAOImp;
import dao.Coupon.CouponNotFoundException;
import db.JDBCUtils;
import db.ResultsUtils;

import java.sql.SQLException;
import java.util.*;

public class CustomersDAOImp implements CustomersDAO {

    private final String QUERY_INSERT =
                    "INSERT INTO groupon.customers (firstName, lastName, email, password) VALUES (?, ?, ?, ?);";
    private final String QUERY_DELETE =
                    "DELETE FROM groupon.customers WHERE id = ?;";
    private final String QUERY_UPDATE =
                    "UPDATE groupon.customers SET firstName = ?, lastName = ?, email = ?, password = ? WHERE id = ?;";
    private final String QUERY_SELECT_ALL =
                    "SELECT id, firstName, lastName, email, password FROM groupon.customers;";
    private final String QUERY_SELECT_BY_ID =
                    "SELECT id, firstName, lastName, email, password FROM groupon.customers WHERE id = ?;";
    private final String QUERY_CHECK_EMAIL_EXISTS =
                    "SELECT EXISTS (SELECT  email FROM groupon.customers WHERE email = ?) as res;";
    private final String QUERY_EXISTS_BY_EMAIL_PASSWORD =
                    "SELECT EXISTS(SELECT id FROM groupon.customers WHERE email = ? and password = ?) as res;";
    private final String QUERY_SELECT_CUSTOMER_BY_EMAIL_PASSWORD =
                    "SELECT  id, firstName, lastName, email, password  FROM groupon.customers WHERE email = ? and password = ?;";

    private final String QUERY_GET_LAST_CUSTOMER_ID =
                    "SELECT id, firstName, lastName, email, password FROM groupon.customers WHERE id = LAST_INSERT_ID();";

    @Override
    public boolean isCustomersExists(String email, String password) throws SQLException, InterruptedException {
        System.out.println(String.format("CustomersDAOImp --> isCustomersExists --> email %s, password %s.", email, password));
        boolean result = false;
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, email);
        map.put(2, password);
        List<?> res  = JDBCUtils.executeResults(QUERY_EXISTS_BY_EMAIL_PASSWORD, map);
        for (Object row : res){
            if (ResultsUtils.fromHashMapToBoolean((HashMap<Integer, Object>) row)){
                result = true;
                break;
            }
        }
        System.out.println("CustomersDAOImp --> isCustomersExists ------------>" + result);
        return result;
    }

    @Override
    public void addCustomer(Customer customer) throws CustomerGeneralException {
        System.out.println("CustomersDAOImp --> addCustomer ------------> params: " + customer.toString());
        try {
            Map<Integer, Object> map = new HashMap<>();
            map.put(1, customer.getFirstName());
            map.put(2, customer.getLastName());
            map.put(3, customer.getEmail());
            map.put(4, customer.getPassword());
            JDBCUtils.execute(QUERY_INSERT, map);
        }catch (Exception e){
            throw new CustomerGeneralException(e.getMessage());
        }
    }


    @Override
    public void updateCustomer(Customer customer) throws SQLException, InterruptedException {
        System.out.println("CustomersDAOImp --> updateCustomer ------------> params: " + customer.toString());
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, customer.getFirstName());
        map.put(2, customer.getLastName());
        map.put(3, customer.getEmail());
        map.put(4, customer.getPassword());
        map.put(5, customer.getId());
        JDBCUtils.execute(QUERY_UPDATE, map);
    }

    @Override
    public void deleteCustomer(Customer customer) throws CustomerGeneralException {
        System.out.println("CustomersDAOImp --> deleteCustomer ------------> params: " + customer.toString());
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, customer.getId());
        try {
            JDBCUtils.execute(QUERY_DELETE, map);
        }catch (Exception e){
            throw new CustomerGeneralException(e.getMessage());
        }
    }

    @Override
    public List<Customer> getAllCustomer() throws SQLException, InterruptedException {
        System.out.println("CustomersDAOImp --> getAllCustomer ------------>");
        return getCustomers(QUERY_SELECT_ALL);
    }

    @Override
    public Customer getOneCustomer(int customerId) throws SQLException, InterruptedException, CustomerNotFoundExcepton {
        System.out.println("CustomersDAOImp --> getOneCustomer ------------> params: " + customerId);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, customerId);
        return getCustomer(QUERY_SELECT_BY_ID, map).stream().findFirst()
                .orElseThrow(() -> new CustomerNotFoundExcepton(String.format("Customer id %d not found.", customerId)));
    }

    @Override
    public int getLastCustomerId() throws SQLException, InterruptedException, CustomerNotFoundExcepton {
        return getCustomers(QUERY_GET_LAST_CUSTOMER_ID).stream().findFirst().orElseThrow(()->
                new CustomerNotFoundExcepton("Last added customer not found")).getId();
    }

    @Override
    public int getCustomerIdByEmailAndPassword(String email, String password) throws CustomerGeneralException, CustomerNotFoundExcepton {
        System.out.println(String.format("CustomersDAOImp --> getCustomerIdByEmailAndPassword --> email %s, password %s.", email, password));
        Customer customer = null;
            Map<Integer, Object> map = new HashMap<>();
            map.put(1, email);
            map.put(2, password);

        List<?> res;
        try {
            res = JDBCUtils.executeResults(QUERY_SELECT_CUSTOMER_BY_EMAIL_PASSWORD, map);
            for (Object row : res) {
                customer = (Customer) ResultsUtils.fromHashMapToCustomer((HashMap<Integer, Object>) row);
                return customer.getId();
            }
        }catch (Exception e){
            throw new CustomerGeneralException(e.getMessage());
        }
        throw new CustomerNotFoundExcepton("Not found customer by email and password");
    }

    @Override
    public void checkCustomerEmailAndPassword(String email, String password) throws SQLException, InterruptedException, CustomerDuplicateException {

    }

    @Override
    public void checkCustomerEmail(String email) throws SQLException, InterruptedException, CustomerDuplicateException {
        System.out.println("CustomersDAOImp --> checkCustomerEmail ------------> params: " + email);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, email);
        List<?> res = JDBCUtils.executeResults(QUERY_CHECK_EMAIL_EXISTS, map);
        for (Object row : res) {
            if (ResultsUtils.fromHashMapToBoolean((HashMap<Integer, Object>) row)) {
                throw new CustomerDuplicateException(String.format("Customer with email '%s' already exists.", email));
            }
        }
    }


    public List<Customer> getCustomer (String queryString, Map<Integer, Object> map) throws SQLException, InterruptedException {
        List<Customer> customerList = new ArrayList<>();
        CouponDAO couponDAO = new CouponDAOImp();
        Customer customer = null;
        List<?> res;
        res = JDBCUtils.executeResults(queryString, map);
        for (Object row : res) {
            customer = (Customer) ResultsUtils.fromHashMapToCustomer((HashMap<Integer, Object>) row);
            customerList.add(customer);
        }
        try{
            customer.setCouponList(couponDAO.getAllCouponByCustomerId(customer.getId()));
        }catch (CouponNotFoundException exception){}

        return customerList;
    }
    private List<Customer> getCustomers (String queryString) throws SQLException, InterruptedException{
        List<Customer> customerList = new ArrayList<>();
        CouponDAO couponDAO = new CouponDAOImp();
        Customer customer = null;
        List<?> res;
        res = JDBCUtils.executeResults(queryString);
        for (Object row : res) {
            customer = (Customer) ResultsUtils.fromHashMapToCustomer((HashMap<Integer, Object>) row);
            customerList.add(customer);
        }
        for (Customer customer1:customerList) {
            try{
                customer1.setCouponList(couponDAO.getAllCouponByCustomerId(customer1.getId()));
            }catch (CouponNotFoundException exception){
                continue;
            }
        }
        return customerList;
    }
}
