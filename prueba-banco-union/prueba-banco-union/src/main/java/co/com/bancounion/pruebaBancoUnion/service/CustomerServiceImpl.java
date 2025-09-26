package co.com.bancounion.pruebaBancoUnion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import co.com.bancounion.pruebaBancoUnion.model.Customer;
import co.com.bancounion.pruebaBancoUnion.repository.ICustomerRepository;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class CustomerServiceImpl implements ICustomerService {

    private final ICustomerRepository customerRepository;

    
    public CustomerServiceImpl(ICustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    @Transactional
    public Customer updateCustomer(Customer customer) {
        Customer existing = customerRepository.findById(customer.getId())
            .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado con ID: " + customer.getId()));

        if (customer.getPrimerNombre() != null) existing.setPrimerNombre(customer.getPrimerNombre());
        if (customer.getSegundoNombre() != null) existing.setSegundoNombre(customer.getSegundoNombre());
        if (customer.getPrimerApellido() != null) existing.setPrimerApellido(customer.getPrimerApellido());
        if (customer.getSegundoApellido() != null) existing.setSegundoApellido(customer.getSegundoApellido());
        if (customer.getTelefono() != null) existing.setTelefono(customer.getTelefono());

        return customerRepository.save(existing);
    }

    @Override
    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new IllegalArgumentException("Cliente no encontrado con ID: " + id);
        }
        customerRepository.deleteById(id);
    }

    @Override
    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}

