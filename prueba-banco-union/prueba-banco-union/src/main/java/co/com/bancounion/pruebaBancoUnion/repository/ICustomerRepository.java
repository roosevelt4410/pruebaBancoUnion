package co.com.bancounion.pruebaBancoUnion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import co.com.bancounion.pruebaBancoUnion.model.Customer;

public interface ICustomerRepository extends JpaRepository<Customer, Long>{

}
