package bl;

import com.bnhap.groupon.beans.Enums.ClientType;
import dao.Companies.CompanyGeneralException;
import dao.Companies.CompanyNotFoundException;
import dao.Coupon.CouponNotFoundException;
import dao.Customers.CustomerGeneralException;
import dao.Customers.CustomerNotFoundExcepton;
import db.ConnectionPool;

import java.sql.SQLException;

public class LoginManager {

    private static LoginManager instance = null;

    public static  LoginManager getInstance() {

        if (instance == null){
            synchronized ((LoginManager.class)){
                if (instance == null){
                    instance = new LoginManager();
                }
            }
        }
        return  instance;
    }

    public ClientFacade login(String email, String password, ClientType clientType) throws InvalidRegisrationDataException, SQLException, CompanyGeneralException, CompanyNotFoundException, CouponNotFoundException, InterruptedException, CustomerGeneralException, CustomerNotFoundExcepton {

        System.out.println(String.format("LoginManager --> login params: email %s, password %s, clientType %s ", email, password, clientType.name()));

        if (clientType.equals(ClientType.COMPANY)){
            System.out.println("LoginManager --> login creating CompanyFacade");
            return new CompanyFacade(email, password);

        }else if (clientType.equals(ClientType.CUSTOMER)){
            System.out.println("LoginManager --> login creating CustomerFacade");
            return new CustomerFacade(email, password);

        }else{
            System.out.println("LoginManager --> login creating AdminFacade");
            return new AdminFacade(email, password);
        }
    }
}
