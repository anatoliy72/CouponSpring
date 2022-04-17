package bl;

import dao.Customers.CustomerGeneralException;
import dao.Customers.CustomerNotFoundExcepton;

import java.sql.SQLException;

public class CustomerFacade extends ClientFacade {

    private int customerId;

    public CustomerFacade(String email, String password) throws InvalidRegisrationDataException, SQLException, InterruptedException, CustomerGeneralException, CustomerNotFoundExcepton {
        super(email, password);
        if (super.customersDAO.isCustomersExists(this.email, this.password)) {
            this.customerId = super.customersDAO.getCustomerIdByEmailAndPassword(email, password);
            System.out.println(String.format("CustomerFacade --> customerId is %d", customerId));
        } else {
            throw new InvalidRegisrationDataException("Invalid Email Or Password");
        }
    }
}
