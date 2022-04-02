package dao.Companies;

public class DuplicateCompanyException extends Exception{
    public DuplicateCompanyException(String message){
        super(message);
    }
}
