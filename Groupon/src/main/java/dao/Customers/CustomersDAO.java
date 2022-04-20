package dao.Customers;

import com.bnhap.groupon.beans.Client.Customer;

import java.sql.SQLException;
import java.util.List;

public interface CustomersDAO {

    boolean isCustomersExists(String email, String password) throws SQLException, InterruptedException;

    void addCustomer(Customer customer) throws CustomerGeneralException;

    void updateCustomer(Customer customer) throws SQLException, InterruptedException;

    void deleteCustomer(Customer customer) throws CustomerGeneralException;

    List<Customer> getAllCustomer() throws SQLException, InterruptedException;

    Customer getOneCustomer(int customerId) throws SQLException, InterruptedException, CustomerNotFoundExcepton;

    int getCustomerIdByEmailAndPassword(String email, String password) throws CustomerGeneralException, CustomerNotFoundExcepton;

    void checkCustomerEmail(String email) throws SQLException, InterruptedException, CustomerDuplicateException;
}
