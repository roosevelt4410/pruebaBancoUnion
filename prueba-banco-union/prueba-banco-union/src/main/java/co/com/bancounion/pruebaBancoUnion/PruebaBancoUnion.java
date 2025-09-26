package co.com.bancounion.pruebaBancoUnion;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PruebaBancoUnion {

	public static void main(String[] args) {
		SpringApplication.run(PruebaBancoUnion.class, args);
		System.out.println(getGreeting("es"));
		System.out.println(calculateGrade(60));
		List<String> lista = getList();
		System.out.println(lista);
	}
	
	 public static List<String> getList() {
		    return Arrays.asList("A", "B", "C");
		}
	
	 public static String calculateGrade(int score) {
	        if (score >= 90) {
	            return "A";
	        } else if (score >= 80) {
	            return "B";
	        } else if (score >= 70) {
	            return "C";
	        } else if (score >= 60) {
	            return "D";
	        } else {
	            return "F";
	        }
	    }
	
	 public static String getGreeting(String language) {
		    switch (language) {
		        case "español":
		        case "spanish":
		        case "es":
		            return "Hola";
		        case "inglés":
		        case "english":
		        case "en":
		            return "Hello";
		        case "francés":
		        case "french":
		        case "fr":
		            return "Bonjour";
		        default:
		            return "Hello"; 
		    }
		}
	 
	

}
