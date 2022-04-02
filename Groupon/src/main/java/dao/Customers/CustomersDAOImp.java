package dao.Customers;

import com.bnhap.groupon.beans.Client.CustomerImp;

import java.util.List;

public class CustomersDAOImp implements CustomersDAO{
    @Override
    public boolean isCustomersExists(String email, String password) {
        return false;
    }

    @Override
    public void addCustomer(CustomerImp customer) {

    }

    @Override
    public void updateCustomer(CustomerImp customer) {

    }

    @Override
    public void deleteCustomer(CustomerImp customer) {

    }

    @Override
    public List<CustomerImp> getAllCustomer() {
        return null;
    }

    @Override
    public CustomerImp getOneCustomer(int customerId) {
        return null;
    }
}
