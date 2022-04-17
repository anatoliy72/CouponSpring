package dao.Companies;

import com.bnhap.groupon.beans.Client.Company;
import dao.Coupon.CouponNotFoundException;

import java.sql.SQLException;
import java.util.List;

public interface CompaniesDAO {


     boolean isCompanyExists(String emailCompany , String password) throws SQLException, InterruptedException;
     boolean isCompanyExistsByName(String nameCompany) throws SQLException, InterruptedException;
     void addCompany(Company company) throws SQLException, InterruptedException;
     void updateCompany(Company company) throws SQLException, InterruptedException;
     void  deleteCompany(int companyId) throws CompanyGeneralException;
     List<Company> getAllCompanies() throws CompanyGeneralException;
     Company getOneCompany(int companyId) throws CompanyGeneralException, CompanyNotFoundException, SQLException, CouponNotFoundException, InterruptedException;
     Company getCompanyByEmail(String email) throws CompanyGeneralException, CompanyNotFoundException, SQLException, CouponNotFoundException, InterruptedException;
     int getLastCompanyId() throws SQLException, InterruptedException, CompanyNotFoundException, CouponNotFoundException;

}
