import com.bnhap.groupon.beans.Client.Company;
import com.bnhap.groupon.beans.Client.CompanyImp;
import dao.Companies.CompaniesDaoImp;
import dao.Companies.CompanyNotFoundException;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CompanyDaoTest {

    public static void main(String[] args) throws SQLException, InterruptedException, CompanyNotFoundException {
        CompaniesDaoImp companiesDaoImp = new CompaniesDaoImp();
        //CompanyImp company1 = new CompanyImp(0, "company1","company@mail.com", "password", null);
        //companiesDaoImp.addCompany(company1);
        //List<CompanyImp> companyImpList = companiesDaoImp.getAllCompanies();
        //Company company = companiesDaoImp.getOneCompany(2);
        //System.out.println(company.toString());
    }


}
