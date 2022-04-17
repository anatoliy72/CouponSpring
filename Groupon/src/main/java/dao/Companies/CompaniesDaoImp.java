package dao.Companies;

import com.bnhap.groupon.beans.Client.Company;
import dao.Coupon.CouponDAO;
import dao.Coupon.CouponDAOImp;
import dao.Coupon.CouponNotFoundException;
import db.JDBCUtils;
import db.ResultsUtils;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CompaniesDaoImp implements CompaniesDAO {

    private final String QUERY_SELECT_ALL = "SELECT id, name, email, password FROM groupon.companies;";
    private final String QUERY_SELECT_COMPANY_BY_ID = "SELECT id, name, email, password FROM groupon.companies WHERE id = ?;";
    private final String QUERY_SELECT_COMPANY_BY_EMAIL = "SELECT id, name, email, password FROM groupon.companies WHERE email = ?;";
    private final String QUERY_SELECT_COMPANY_BY_NAME = "SELECT id, name, email, password FROM groupon.companies WHERE name = ?;";
    private final String QUERY_SELECT_COMPANY_BY_EMAIL_PASS = "SELECT id, name, email, password FROM groupon.companies WHERE email = ? AND password = ?;";
    private final String QUERY_COMPANY_INSERT = "INSERT INTO groupon.companies (name,email,password)VALUES(?,?,?);";
    private final String QUERY_COMPANY_UPDATE = "UPDATE groupon.companies SET email = ?,password = ? WHERE id = ?;";
    private final String QUERY_COMPANY_DELETE = "DELETE FROM groupon.companies WHERE id = ?;";
    private final String QUERY_GET_LAST_COMPANY_ID = "SELECT id, name, email, password FROM groupon.companies WHERE id = LAST_INSERT_ID();";


    @Override
    public boolean isCompanyExists(String emailCompany , String password) throws SQLException, InterruptedException {
        System.out.println("CompaniesDaoImp ---> isCompanyExists ------------> params: " + emailCompany + " " + password);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, emailCompany);
        map.put(2, password);
        List<?> res;
        res = JDBCUtils.executeResults(QUERY_SELECT_COMPANY_BY_EMAIL_PASS, map);
        if (res.size() > 0) {
            return true;
        }
        return false;
    }
    @Override
    public boolean isCompanyExistsByName(String nameCompany) throws SQLException, InterruptedException {
        System.out.println("CompaniesDaoImp ---> isCompanyExistsByName ------------> params: " + nameCompany);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, nameCompany);
        List<?> res;
        res = JDBCUtils.executeResults(QUERY_SELECT_COMPANY_BY_NAME, map);
        if (res.size() > 0) {
            return true;
        }
        return false;
    }

    @Override
    public void addCompany(Company company) throws SQLException, InterruptedException {
        System.out.println("CompaniesDaoImp ---> addCompany ------------> params: " + company);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, company.getName());
        map.put(2, company.getEmail());
        map.put(3, company.getPassword());
        JDBCUtils.execute(QUERY_COMPANY_INSERT, map);
    }

    @Override
    public void updateCompany(Company company) throws InterruptedException, SQLException {
        System.out.println("CompaniesDaoImp ---> updateCompany ------------> params: " + company);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, company.getEmail());
        map.put(2, company.getPassword());
        map.put(3, company.getId());
        JDBCUtils.execute(QUERY_COMPANY_UPDATE, map);
    }

    @Override
    public void deleteCompany(int companyId) throws CompanyGeneralException {
        System.out.println("CompaniesDaoImp ---> deleteCompany ------------> params: " + companyId);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, companyId);
        try{
        JDBCUtils.execute(QUERY_COMPANY_DELETE, map);}
        catch (Exception e){
            throw new CompanyGeneralException(e.getMessage());
        }
    }

    @Override
    public List<Company> getAllCompanies() throws CompanyGeneralException {
        System.out.println("CompaniesDaoImp ---> getAllCompanies ------------>");
        try{
            return getCompany(QUERY_SELECT_ALL);
        }catch (Exception e){
            throw new CompanyGeneralException(e.getMessage());
        }
    }

    @Override
    public Company getOneCompany(int companyId) throws CompanyGeneralException, CompanyNotFoundException, SQLException, CouponNotFoundException, InterruptedException {
        System.out.println("CompaniesDaoImp ---> getOneCompany ------------> params: " + companyId);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, companyId);
        try{
            return getCompany(QUERY_SELECT_COMPANY_BY_ID, map)
                    .stream().findFirst()
                    .orElseThrow(() -> new CompanyNotFoundException(String.format("Company id %d - not found", companyId)));
        } catch (Exception e) {
            throw e;
        }

    }

    @Override
    public Company getCompanyByEmail(String name) throws CompanyGeneralException, CompanyNotFoundException, SQLException, CouponNotFoundException, InterruptedException {
        System.out.println("CompaniesDaoImp ---> getCompanyByEmail ---> email company: " + name);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, name);
        try{
            return getCompany(QUERY_SELECT_COMPANY_BY_EMAIL, map)
                    .stream().findFirst()
                    .orElseThrow(() -> new CompanyNotFoundException(String.format("Company by email %s - not found", name)));
        } catch (Exception e) {
            throw e;
        }

    }

    @Override
    public int getLastCompanyId() throws SQLException, InterruptedException, CompanyNotFoundException, CouponNotFoundException {
        return getCompany(QUERY_GET_LAST_COMPANY_ID).stream().findFirst().orElseThrow(()-> new CompanyNotFoundException("Last added company not found.")).getId();
    }

    private List<Company> getCompany(String queryString, Map<Integer, Object> map) throws SQLException, InterruptedException, CouponNotFoundException {
        List<Company> companyList = new ArrayList<>();
        CouponDAO couponDAO = new CouponDAOImp();
        Company company;
        List<?> res;
        res = JDBCUtils.executeResults(queryString, map);
        for (Object row : res) {
            company = (Company) ResultsUtils.fromHashMapToCompany((HashMap<Integer, Object>) row);
            company.setCouponList(couponDAO.getAllCouponByCompanyId(company.getId()));
            companyList.add(company);
        }
        return companyList;
    }
    private List<Company> getCompany(String queryString) throws SQLException, InterruptedException, CouponNotFoundException {
        List<Company> companyList = new ArrayList<>();
        CouponDAO couponDAO = new CouponDAOImp();
        Company company;
        List<?> res;
        res = JDBCUtils.executeResults(queryString);
        for (Object row : res) {
            company = (Company) ResultsUtils.fromHashMapToCompany((HashMap<Integer, Object>) row);
            company.setCouponList(couponDAO.getAllCouponByCompanyId(company.getId()));
            companyList.add(company);
        }
        return companyList;
    }



}
