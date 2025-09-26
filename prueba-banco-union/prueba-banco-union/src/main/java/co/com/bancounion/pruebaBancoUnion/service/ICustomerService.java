package co.com.bancounion.pruebaBancoUnion.service;

import java.util.List;
import java.util.Optional;

import co.com.bancounion.pruebaBancoUnion.model.Customer;

public interface ICustomerService  {
	
	Customer createCustomer(Customer customer);            
    Customer updateCustomer(Customer customer);            
    void deleteCustomer(Long id);                         
    Optional<Customer> getCustomerById(Long id);          
    List<Customer> getAllCustomers();                     
}
