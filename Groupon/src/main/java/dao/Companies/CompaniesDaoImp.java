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
    private final String QUERY_SELECT_COMPANY_BY_NAME = "SELECT id, name, email, password FROM groupon.companies WHERE name = ?;";
    private final String QUERY_SELECT_COMPANY_BY_EMAIL = "SELECT id, name, email, password FROM groupon.companies WHERE email = ?;";
    private final String QUERY_SELECT_COMPANY_BY_EMAIL_PASS = "SELECT id, name, email, password FROM groupon.companies WHERE email = ? AND password = ?;";
    private final String QUERY_COMPANY_INSERT = "INSERT INTO groupon.companies (name,email,password)VALUES(?,?,?);";
    private final String QUERY_COMPANY_UPDATE = "UPDATE groupon.companies SET email = ?,password = ? WHERE id = ?;";
    private final String QUERY_COMPANY_DELETE = "DELETE FROM groupon.companies WHERE id = ?;";


    @Override
    public boolean isCompanyExistsByEmail(String email) throws SQLException, InterruptedException {
        //System.out.println("CompaniesDaoImp ---> isCompanyExists ------------> params: " + name + " " + email);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, email);
        List<?> res;
        res = JDBCUtils.executeResults(QUERY_SELECT_COMPANY_BY_EMAIL, map);
        if (res.size() > 0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isCompanyExists(String emailCompany, String password) throws SQLException, InterruptedException {
        //System.out.println("CompaniesDaoImp ---> isCompanyExists ------------> params: " + emailCompany + " " + password);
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
        //System.out.println("CompaniesDaoImp ---> isCompanyExistsByName ------------> params: " + nameCompany);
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
        //System.out.println("CompaniesDaoImp ---> addCompany ------------> params: " + company);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, company.getName());
        map.put(2, company.getEmail());
        map.put(3, company.getPassword());
        JDBCUtils.execute(QUERY_COMPANY_INSERT, map);
        System.out.println("Company added: " + company.toString());
    }

    @Override
    public void updateCompany(Company company) throws InterruptedException, SQLException {
        //System.out.println("CompaniesDaoImp ---> updateCompany ------------> params: " + company);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, company.getEmail());
        map.put(2, company.getPassword());
        map.put(3, company.getId());
        JDBCUtils.execute(QUERY_COMPANY_UPDATE, map);
        System.out.println("Company updated: " + company.toString());
    }

    @Override
    public void deleteCompany(int companyId) throws CompanyGeneralException {
        //System.out.println("CompaniesDaoImp ---> deleteCompany ------------> params: " + companyId);
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, companyId);
        try {
            JDBCUtils.execute(QUERY_COMPANY_DELETE, map);
        } catch (Exception e) {
            throw new CompanyGeneralException(e.getMessage());
        }
        System.out.println("CompanyId deleted: " + companyId);
    }

    @Override
    public List<Company> getAllCompanies() throws CompanyGeneralException {
        //System.out.println("CompaniesDaoImp ---> getAllCompanies ------------>");
        List<Company> companyList = null;
        try {
            companyList = getCompany(QUERY_SELECT_ALL);
        } catch (Exception e) {
            throw new CompanyGeneralException(e.getMessage());
        }
        companyList.forEach(System.out::println);
        return companyList;
    }

    @Override
    public Company getOneCompany(int companyId) throws CompanyGeneralException {
        //System.out.println("CompaniesDaoImp ---> getOneCompany ------------> params: " + companyId);
        Company company = null;
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, companyId);
        try {
            company = getCompany(QUERY_SELECT_COMPANY_BY_ID, map)
                    .stream().findFirst()
                    .orElseThrow(() -> new CompanyNotFoundException(String.format("Company id %d - not found", companyId)));
        } catch (Exception e) {
            throw new CompanyGeneralException(e.getMessage());
        }
        System.out.println("Return company by id " + companyId);
        System.out.println(company.toString());
        return company;
    }

    @Override
    public Company getCompanyByEmail(String name) throws CompanyGeneralException, CompanyNotFoundException, SQLException, CouponNotFoundException, InterruptedException {
        //System.out.println("CompaniesDaoImp ---> getCompanyByEmail ---> email company: " + name);
        Company company = null;
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, name);
        try {
            company = getCompany(QUERY_SELECT_COMPANY_BY_EMAIL, map)
                    .stream().findFirst()
                    .orElseThrow(() -> new CompanyNotFoundException(String.format("Company by email %s - not found", name)));
        } catch (Exception e) {
            throw e;
        }
        System.out.println("Return company by email " + company.toString());
        return company;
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
