import com.banhap.groupon.beans.Client.Company;
import com.banhap.groupon.beans.Client.Customer;
import com.banhap.groupon.exceptions.ErrMessage;
import com.banhap.groupon.exceptions.GrouponGenerateException;
import com.banhap.groupon.repos.CompanyRepository;
import com.banhap.groupon.repos.CouponRepository;
import com.banhap.groupon.repos.CustomerRepository;
import com.banhap.groupon.security.ClientType;
import com.banhap.groupon.security.LoginManager;
import com.banhap.groupon.services.AdminServiceImp;
import com.banhap.groupon.services.ClientService;
import org.hibernate.annotations.Any;
import org.junit.Rule;
import org.junit.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Answers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnit;
import org.mockito.junit.MockitoRule;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;


public class AdminServiceTest {

    @Rule
    public MockitoRule mockitoRule = MockitoJUnit.rule();

    @InjectMocks
    AdminServiceImp adminServiceIml;

    @Mock
    LoginManager loginManager;

    @Mock
    CompanyRepository companyRepository;

    @Mock
    CustomerRepository customerRepository;

    @Mock
    CouponRepository couponRepository;

    Company company1, company2;
    List<Company> companyList;
    String email, password = "";

    @BeforeAll
    void setUp() {
        company1 = Company.builder().id(1).name("company1").email("email1@gmail.com").password("password1").build();
        company2 = Company.builder().id(2).name("company2").email("email2@gmail.com").password("password2").build();
        companyList = new ArrayList<>();
        companyList.add(company1);
        companyList.add(company2);

    }

    @Test
    public void testGetAllCompanies_ok() {
        when(companyRepository.findAll()).thenReturn(companyList);
        List<Company> listCo = adminServiceIml.getAllCompanies();
        verify(companyRepository).findAll();
    }

    @Test
    public void testAddCompany_ok() throws GrouponGenerateException {
            company1 = Company.builder().id(1).name("company1").email("email1@gmail.com").password("password1").build();
            when(companyRepository.existsByEmail(company1.getEmail())).thenReturn(false);
            //when(companyRepository.existsByPassword(company1.getName())).thenReturn(false);
            adminServiceIml.addCompany(company1);
            verify(companyRepository,times(1)).save(company1);

    }

    @Test (expected = GrouponGenerateException.class)
    public void testAddCompanyDuplicateEmail_not_ok() throws GrouponGenerateException {
        company1 = Company.builder().id(1).name("company1").email("email1@gmail.com").password("password1").build();
        when(companyRepository.existsByEmail(company1.getEmail())).thenReturn(true);
        adminServiceIml.addCompany(company1);
        verify(companyRepository,times(1)).save(company1);

    }
    @Test (expected = GrouponGenerateException.class)
    public void testAddCompanyDuplicateName_not_ok() throws GrouponGenerateException {
        company1 = Company.builder().id(1).name("company1").email("email1@gmail.com").password("password1").build();
        when(companyRepository.existsByEmail(company1.getEmail())).thenReturn(false);
        when(companyRepository.existsByName(company1.getName())).thenReturn(true);
        adminServiceIml.addCompany(company1);
        verify(companyRepository,times(1)).save(company1);
    }
    @Test
    public void testDeleteCompany_ok(){
        company1 = Company.builder().id(1).name("company1").email("email1@gmail.com").password("password1").build();
        doNothing().when(companyRepository).deleteById(company1.getId());
        adminServiceIml.deleteCompany(company1.getId());
        verify(companyRepository).deleteById(company1.getId());
    }
    @Test
    public  void  testUpdateCompany_ok() throws GrouponGenerateException {
        company1 = Company.builder().id(1).name("company1").email("email1@gmail.com").password("password1").build();
        when(companyRepository.findByName(company1.getName())).thenReturn(Optional.ofNullable(company1));
        when((companyRepository).saveAndFlush(company1)).thenReturn(company1);
        company1.setEmail("emailAfterUpdate@gmail.com");
        adminServiceIml.updateCompany(company1);
        verify(companyRepository).saveAndFlush(company1);
    }
    @Test (expected = GrouponGenerateException.class)
    public  void  testUpdateCompany_not_Ok() throws GrouponGenerateException {
        company1 = Company.builder().id(1).name("company1").email("email1@gmail.com").password("password1").build();
        when(companyRepository.existsByIdAndName(company1.getId(), company1.getName())).thenReturn(false);
        adminServiceIml.updateCompany(company1);
    }
    @Test
    public  void  testGetOneCompany_ok(){
        company1 = Company.builder().id(1).name("company1").email("email1@gmail.com").password("password1").build();
        when((companyRepository.findById(company1.getId()))).thenReturn(Optional.of(company1));
        adminServiceIml.getCompany(company1.getId());
        verify(companyRepository).findById(company1.getId());
    }

    @Test(expected = GrouponGenerateException.class)
    public void testAddCustomerWithSameEmail_not_Ok() throws GrouponGenerateException{
        Customer customer = Customer.builder()
                .firstName("firstName")
                .lastName("lastName")
                .email("customer@email.com")
                .password("password")
                .build();
        when(customerRepository.existsByEmail(customer.getEmail())).thenReturn(true);
        adminServiceIml.addCustomer(customer);
    }
    @Test
    public void testAddCustomer_Ok() throws GrouponGenerateException{
        Customer customer = Customer.builder()
                .firstName("firstName")
                .lastName("lastName")
                .email("customer@email.com")
                .password("password")
                .build();
        when(customerRepository.existsByEmail(customer.getEmail())).thenReturn(false);
        adminServiceIml.addCustomer(customer);
        verify(customerRepository).save(customer);
    }
    @Test(expected = GrouponGenerateException.class)
    public void testUpdateCustomerId_not_ok() throws GrouponGenerateException{
        Customer customer = Customer.builder()
                .id(1)
                .firstName("firstName")
                .lastName("lastName")
                .email("customer@email.com")
                .password("password")
                .build();
        Customer customerToUpdate = Customer.builder()
                .id(2)
                .firstName("firstName")
                .lastName("lastName")
                .email("customer@email.com")
                .password("password")
                .build();
        when(customerRepository.findByEmail("customer@email.com")).thenReturn(Optional.of(customer));
        adminServiceIml.updateCustomer(customerToUpdate);
        verify(customerRepository).findByEmail("customer@email.com");
    }
    @Test(expected = Exception.class)
    public void testUpdateCustomer_General_Error() throws GrouponGenerateException{
        Customer customer = Customer.builder()
                .id(1)
                .firstName("firstName")
                .lastName("lastName")
                .email("customer@email.com")
                .password("password")
                .build();
        //when(customerRepository.findByEmail("customer@email.com")).thenReturn(Optional.of(customer));
        //todo how to catch the exception in service?
        when(customerRepository.saveAndFlush(customer)).thenThrow(new Exception("Global exception"));
        adminServiceIml.updateCustomer(customer);
    }

    @Test()
    public void testUpdateCustomerId_ok() throws GrouponGenerateException{
        Customer customer = Customer.builder()
                .id(1)
                .firstName("firstName")
                .lastName("lastName")
                .email("customer1@email.com")
                .password("password")
                .build();
        Customer customerToUpdate = Customer.builder()
                .id(1)
                .firstName("firstName")
                .lastName("lastNameUpdated")
                .email("customer1@email.com")
                .password("password")
                .build();

        when(customerRepository.findByEmail(customer.getEmail())).thenReturn(Optional.of(customer));
        adminServiceIml.updateCustomer(customerToUpdate);
        verify(customerRepository).findByEmail(customer.getEmail());
    }
    @Test
    public void testDeleteCustomer_ok() throws GrouponGenerateException{
        Customer customer = Customer.builder()
                .id(1)
                .firstName("firstName")
                .lastName("lastName")
                .email("customer@email.com")
                .password("password")
                .build();
        doNothing().when(customerRepository).deleteHistoryPurchasedCouponsByCustomerId(customer.getId());
        doNothing().when(customerRepository).deleteById(customer.getId());
        adminServiceIml.deleteCustomer(customer);
        verify(customerRepository).deleteHistoryPurchasedCouponsByCustomerId(customer.getId());
        verify(customerRepository).deleteById(customer.getId());
    }
    @Test
    public void testGetAllCustomers_ok() throws GrouponGenerateException{
        Customer customer = Customer.builder()
                .id(1)
                .firstName("firstName")
                .lastName("lastName")
                .email("customer@email.com")
                .password("password")
                .build();
        Customer customer2 = Customer.builder()
                .id(2)
                .firstName("firstName2")
                .lastName("lastName2")
                .email("customer2@email.com")
                .password("password")
                .build();
        List<Customer> customers = new ArrayList<>();
        customers.add(customer);
        customers.add(customer2);
        when(customerRepository.findAll()).thenReturn(customers);
        adminServiceIml.getAllCustomers();
        verify(customerRepository).findAll();

    }
    @Test
    public void test_Get_One_Customer_ok() throws GrouponGenerateException{
        Customer customer = Customer.builder()
                .id(1)
                .firstName("firstName")
                .lastName("lastName")
                .email("customer@email.com")
                .password("password")
                .build();
        when(customerRepository.findById(customer.getId())).thenReturn(Optional.of(customer));
        adminServiceIml.getOneCustomers(customer.getId());
        verify(customerRepository).findById(customer.getId());
    }
}

