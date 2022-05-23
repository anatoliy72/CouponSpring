package validator;

import com.banhap.couponSpring.model.Customer;
import com.banhap.couponSpring.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;


@Component
public class CustomerValidator implements Validator {


    @Autowired
    private CustomerRepository customerRepository;


    @Override
    public boolean supports(Class<?> clazz) {
        return Customer.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Customer customer = (Customer) target;
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "firstname", "Required");
        if (customer.getFirstName().length() < 6 || customer.getFirstName().length() > 32) {
            errors.rejectValue("firstname", "Size.customer.firstname");
        }

        if (customerRepository.existsByEmail(customer.getEmail())) {
            errors.rejectValue("email", "Duplicate.customer.email");
        }

        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "password", "Required");
        if (customer.getPassword().length() < 6 || customer.getPassword().length() > 32) {
            errors.rejectValue("password", "Size.customer.password");
        }

    }
}
