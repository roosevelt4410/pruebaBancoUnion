package co.com.bancounion.pruebaBancoUnion.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import co.com.bancounion.pruebaBancoUnion.model.Customer;
import co.com.bancounion.pruebaBancoUnion.service.ICustomerService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final ICustomerService serviceCustomer;

    public CustomerController(ICustomerService service) {
        this.serviceCustomer = service;
    }

    @GetMapping
    public List<Customer> listar() {
        return serviceCustomer.getAllCustomers();
    }

    @PostMapping("/guardarCliente")
    public ResponseEntity<Map<String, String>> crear(@Valid @RequestBody Customer cliente) {
        Customer saved = serviceCustomer.createCustomer(cliente);
        Map<String, String> response = new HashMap<>();
        response.put("idTx", saved.getIdTx());
        response.put("mensaje", "Cliente " + saved.getNumeroDocumento() + " almacenado de forma exitosa.");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public Customer obtener(@PathVariable Long id) {
        return serviceCustomer.getCustomerById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> actualizar(
            @PathVariable Long id,
            @RequestBody Customer cliente) {

        Customer existente = serviceCustomer.getCustomerById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Cliente no encontrado con ID: " + id));

        if (cliente.getPrimerNombre() != null) existente.setPrimerNombre(cliente.getPrimerNombre());
        if (cliente.getSegundoNombre() != null) existente.setSegundoNombre(cliente.getSegundoNombre());
        if (cliente.getPrimerApellido() != null) existente.setPrimerApellido(cliente.getPrimerApellido());
        if (cliente.getSegundoApellido() != null) existente.setSegundoApellido(cliente.getSegundoApellido());
        if (cliente.getTelefono() != null) existente.setTelefono(cliente.getTelefono());

        Customer actualizado = serviceCustomer.updateCustomer(existente);

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
    	serviceCustomer.deleteCustomer(id);
    }
}