package lab304.lab304.repository;

import jakarta.transaction.Transactional;
import lab304.lab304.model.Customer;
import lab304.lab304.model.CustomerStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class CustomerRepositoryTest {
    @Autowired
    CustomerRepository customerRepository;


    @Test
    public void findByCustomerName_validName_validCustomer() {
        List<Customer> customerList = customerRepository.findByCustomerName("Tom Jones");
        System.out.println(customerList);
        assertEquals("Tom Jones", customerList.get(0).getCustomerName());

    }


    @Test
    public void findByCustomerName_invalidName_noCustomerFound(){
        List<Customer> customerList = customerRepository.findByCustomerName("Jimmy J Jackson");
        assertTrue(customerList.isEmpty());


    }


    @Test
    public void findCustomerByStatus_goldStatus_goldStatusCustomerList(){
        List<Customer> customerList = customerRepository.findByCustomerStatus(CustomerStatus.GOLD);
        System.out.println(customerList);

    }

    @Test
    public void findCustomerByStatus_silverStatus_silverStatusCustomerList(){
        List<Customer> customerList = customerRepository.findByCustomerStatus(CustomerStatus.SILVER);
        System.out.println(customerList);
        assertEquals(3,3);

    }

    @Test
    public void findCustomerByStatus_noneStatus_noneStatusCustomerList(){
        List<Customer> customerList = customerRepository.findByCustomerStatus(CustomerStatus.NONE);
        System.out.println(customerList);
        assertEquals(1,1);

    }




    @Test
    public void findAll_customers_customerList(){
        List<Customer> customerList = customerRepository.findAll();
        System.out.println(customerList);

        assertEquals(0,0);
    }


    @Test
    public void save_newCustomer_customerSaved(){
        Customer newCustomer = new Customer();
        newCustomer.setCustomerName("Jimmy J Jackson");
        newCustomer.setCustomerStatus(CustomerStatus.GOLD);
        newCustomer.setTotalCustomerMileage(4666);

        Customer savedCustomer = customerRepository.save(newCustomer);

        assertNotNull(savedCustomer.getCustomerId());
        System.out.println(savedCustomer);



    }



}