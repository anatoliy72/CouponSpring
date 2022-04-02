package dao.Companies;

import com.bnhap.groupon.beans.Client.Client;
import com.bnhap.groupon.beans.Client.Company;
import com.bnhap.groupon.beans.Client.CompanyImp;
import com.bnhap.groupon.beans.Coupon.Coupon;
import dao.Coupon.CouponDAO;
import dao.Coupon.CouponDAOImp;
import db.JDBCUtils;
import db.ResultsUtils;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CompaniesDaoImp implements CompaniesDAO {

    private String QUERY_SELECT_ALL = "SELECT `companies`.`id`, `companies`.`name`, `companies`.`email`, `companies`.`password` FROM `groupon`.`companies`;";
    private String QUERY_SELECT_COMPANY = "SELECT `companies`.`id`, `companies`.`name`, `companies`.`email`, `companies`.`password` FROM `groupon`.`companies` WHERE `id` = ?;";
    private String QUERY_COMPANY_INSERT = "INSERT INTO `groupon`.`companies` (`name`,`email`,`password`)VALUES(?,?,?);";
    private String QUERY_COMPANY_UPDATE = "UPDATE `groupon`.`companies` SET `email` = ?,`password` = ? WHERE `id` = ?;";
    private String QUERY_COMPANY_DELETE = "DELETE FROM `groupon`.`companies` WHERE  `id` = ?;";

    @Override
    public boolean isCompanyExists(int companyId) {
        return false;
    }

    @Override
    public void addCompany(CompanyImp company) throws SQLException, InterruptedException {

        Map<Integer, Object> map = new HashMap<>();
        map.put(1, company.getName());
        map.put(2, company.getEmail());
        map.put(3, company.getPassword());
        JDBCUtils.execute(QUERY_COMPANY_INSERT, map);
    }

    @Override
    public void updateCompany(CompanyImp company) throws SQLException, InterruptedException, DuplicateCompanyException {

        Map<Integer, Object> map = new HashMap<>();
        map.put(1, company.getName());
        map.put(2, company.getEmail());
        map.put(3, company.getPassword());
        map.put(4, company.getId());
        try {
            JDBCUtils.execute(QUERY_COMPANY_UPDATE, map);
        }catch (SQLException sqlException){
            throw new DuplicateCompanyException(String.format("Duplicate company %s found. Error code message %s", company.getName(), sqlException.getErrorCode()));
        }
    }

    @Override
    public void deleteCompany(CompanyImp company) throws SQLException, InterruptedException {
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, company.getName());
        JDBCUtils.execute(QUERY_COMPANY_DELETE, map);
    }

    @Override
    public List<CompanyImp> getAllCompanies() throws SQLException, InterruptedException {
        List<CompanyImp> companyImpsList = new ArrayList<>();
        Map<Integer, Object> map = new HashMap<>();
        //todo select coupon's company
        return getCompany(QUERY_SELECT_ALL, map);

    }

    @Override
    public CompanyImp getOneCompany(int companyId) throws SQLException, InterruptedException, CompanyNotFoundException {
        CouponDAO couponDAO = new CouponDAOImp();
        Map<Integer, Object> map = new HashMap<>();
        map.put(1, companyId);
        List<CompanyImp> companyImpList = getCompany(QUERY_SELECT_COMPANY, map);

        if (companyImpList.size() == 0){
            throw new CompanyNotFoundException(String.format("Company id %d - not found", companyId));
        }
        CompanyImp company = companyImpList.get(0);
        company.setCouponList(couponDAO.getAllCoupon(companyId));
        return company;
    }

    private List<CompanyImp> getCompany(String queryString, Map<Integer, Object> map) throws SQLException, InterruptedException {
        List<CompanyImp> companyImpList = new ArrayList<>();
        CouponDAO couponDAO = new CouponDAOImp();
        CompanyImp company;
        List<?> res;

        if (map.size() > 0) {
             res = JDBCUtils.executeResults(queryString, map);
        }else{
            res = JDBCUtils.executeResults(queryString);
        }
        for (Object row : res) {
            company = (CompanyImp) ResultsUtils.fromHashMapToCompany((HashMap<Integer, Object>) row);
            company.setCouponList(couponDAO.getAllCoupon(company.getId()));
            companyImpList.add(company);
        }
        return companyImpList;
    }
}
