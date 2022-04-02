package dao.Companies;

import com.bnhap.groupon.beans.Client.CompanyImp;

import java.sql.SQLException;
import java.util.List;

public interface CompaniesDAO {

     boolean isCompanyExists(int companyId);
     void addCompany(CompanyImp company) throws SQLException, InterruptedException;
     void updateCompany(CompanyImp company) throws SQLException, InterruptedException, DuplicateCompanyException;
     void  deleteCompany(CompanyImp company) throws SQLException, InterruptedException;
     List<CompanyImp> getAllCompanies() throws SQLException, InterruptedException;
     CompanyImp getOneCompany(int companyId) throws SQLException, InterruptedException, CompanyNotFoundException;



}
