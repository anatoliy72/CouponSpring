package bl;

import com.bnhap.groupon.beans.Category.Category;
import com.bnhap.groupon.beans.Client.Customer;
import com.bnhap.groupon.beans.Coupon.Coupon;
import dao.Coupon.CouponDuplicateException;
import dao.Coupon.CouponGeneralException;
import dao.Coupon.CouponNotFoundException;
import dao.Customers.CustomerGeneralException;
import dao.Customers.CustomerNotFoundExcepton;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerFacade extends ClientFacade {

    private int customerId;

    public CustomerFacade(String email, String password) throws InvalidRegisrationDataException,CustomerGeneralException {
        super(email, password);
        try{
            if (super.customersDAO.isCustomersExists(this.email, this.password)) {
                this.customerId = super.customersDAO.getCustomerIdByEmailAndPassword(email, password);
                System.out.println(String.format("CustomerFacade --> customerId is %d", customerId));
            } else {
                throw new InvalidRegisrationDataException("Invalid Email Or Password");
            }
        }catch (InvalidRegisrationDataException invalidRegisrationDataException){
            throw invalidRegisrationDataException;
        }catch (Exception ex){
            throw new CustomerGeneralException(ex.getMessage());
        }
    }

    public void purchaseCoupon(Coupon coupon) throws CouponDuplicateException, CouponGeneralException {
        System.out.println("CustomerFacade ---> purchaseCoupon --> start param: " + coupon.toString());
        try {
            if (super.customerCouponDAO.getCustomerCouponsByCustomers(customerId).size() > 0) {
                throw new CouponDuplicateException(String.format("CouponId %d already purchased.", coupon.getId()));
            } else if (coupon.getAmount() == 0) {
                throw new CouponGeneralException("Coupon amounts is zero.");
            } else if (coupon.getEndDate().isBefore(LocalDate.now())) {
                throw new CouponGeneralException(String.format("Coupon's date %s is expired.", coupon.getEndDate().toString()));
            }
            coupon.setAmount(coupon.getAmount() - 1);
            super.couponDAO.updateCoupon(coupon);
            super.customerCouponDAO.addCustomerCoupon(customerId, coupon.getId());
        }catch (CouponDuplicateException couponDuplicateException){
            throw new CouponDuplicateException(couponDuplicateException.getMessage());
        }catch (Exception ex){
            throw new CouponGeneralException(ex.getMessage());
        }
    }

    public List<Coupon> getCustomerCoupon() {
        System.out.println("CustomerFacade ---> getCustomerCoupon --> start");
        List<Coupon> couponList = null;
        try{
            couponList = super.couponDAO.getAllCouponByCustomerId(customerId);
        }catch (CouponNotFoundException couponNotFoundException){
            System.out.println(couponNotFoundException.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return couponList;
    }

    public List<Coupon> getCustomerCoupon(Category category) {
        System.out.println("CustomerFacade ---> purchaseCoupon --> start category: " + category.toString());
        List<Coupon> couponList = null;
        try{
            couponList = super.couponDAO.getAllCouponByCustomerId(customerId)
                    .stream()
                    .filter(coupon -> coupon.getCategoryId() == category.getId())
                    .collect(Collectors.toList());
        }catch (CouponNotFoundException couponNotFoundException){
            System.out.println(couponNotFoundException.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return couponList;
    }

    public List<Coupon> getCustomerCoupon(double maxPrice) {
        System.out.println("CustomerFacade ---> purchaseCoupon --> start maxPrice: " + maxPrice);
        List<Coupon> couponList = null;
        try{
            couponList = super.couponDAO.getAllCouponByCustomerId(customerId)
                    .stream()
                    .filter(coupon -> coupon.getPrice() <= maxPrice)
                    .collect(Collectors.toList());
        } catch (CouponNotFoundException couponNotFoundException){
            System.out.println(couponNotFoundException.getMessage());
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
        return couponList;
    }

    public Customer getCustomerDetails() throws CustomerNotFoundExcepton, CustomerGeneralException  {
        Customer customer = null;
        System.out.println("CustomerFacade ---> getCustomerDetails --> start");
        try {
            customer = super.customersDAO.getOneCustomer(customerId);
        }catch (CustomerNotFoundExcepton ex){
            throw ex;
        }catch (Exception e){
            throw  new CustomerGeneralException(e.getMessage());
        }
        return customer;
    }


}
