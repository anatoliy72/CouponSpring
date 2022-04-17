package dao.Coupon;

public class CouponNotFoundException extends  Exception{
    CouponNotFoundException(String messageError){
        super(messageError);
    }
}
