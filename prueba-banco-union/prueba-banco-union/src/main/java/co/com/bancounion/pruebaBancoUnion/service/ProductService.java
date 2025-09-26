package co.com.bancounion.pruebaBancoUnion.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.bancounion.pruebaBancoUnion.model.Product;
import co.com.bancounion.pruebaBancoUnion.repository.IProductRepository;
import jakarta.validation.Valid;

@Service
public class ProductService {
	
	@Autowired
	IProductRepository repository;
	
	public List<Product> buscarPorCategoria(String categoria) {
	    List<Product> productos = repository.findByCategoria(categoria);
	    if (productos.isEmpty()) {
	        throw new RuntimeException("No se encontraron productos en la categoría: " + categoria);
	    }
	    return productos;
	}
	

	public Product saveProduct(@Valid Product product) {
		// TODO Auto-generated method stub
		return null;
	}
}
