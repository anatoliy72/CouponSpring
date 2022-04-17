package dao.Customers;

public class CustomerDuplicateException extends Exception{
    public CustomerDuplicateException(String message){
        super(message);
    }
}
