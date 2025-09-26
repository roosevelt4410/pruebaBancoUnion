package co.com.bancounion.pruebaBancoUnion.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Product {
	 	
		@Id
		private Long id;

	    @NotBlank(message = "El nombre es obligatorio")
	    private String name;

	    @NotNull(message = "El precio no puede ser nulo")
	    @Min(value = 1, message = "El precio debe ser mayor a 0")
	    private Double price;
	    
	    private String categoria;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public Double getPrice() {
			return price;
		}

		public void setPrice(Double price) {
			this.price = price;
		}
	    
	    
}
