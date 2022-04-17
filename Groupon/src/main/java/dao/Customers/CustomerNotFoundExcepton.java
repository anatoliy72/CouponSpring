package dao.Customers;

public class CustomerNotFoundExcepton extends Exception{
    public CustomerNotFoundExcepton(String messageException){
        super(messageException);
    }
}
