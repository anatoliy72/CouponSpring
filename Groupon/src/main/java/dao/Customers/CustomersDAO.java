package dao.Customers;

import com.bnhap.groupon.beans.Client.CustomerImp;

import java.util.List;

public interface CustomersDAO {

    boolean isCustomersExists(String email, String password);
    void addCustomer(CustomerImp customer);
    void updateCustomer(CustomerImp customer);
    void deleteCustomer(CustomerImp customer);
    List<CustomerImp> getAllCustomer();
    CustomerImp getOneCustomer(int customerId);

}
