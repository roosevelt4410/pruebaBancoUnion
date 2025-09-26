package co.com.bancounion.pruebaBancoUnion.Exception;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import co.com.bancounion.pruebaBancoUnion.model.Customer;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();


        String idTx = ex.getBindingResult().getTarget() instanceof Customer 
                        ? ((Customer) ex.getBindingResult().getTarget()).getIdTx() 
                        : "N/A";

        String mensajeErrores = ex.getBindingResult().getFieldErrors().stream()
            .map(fe -> {
                if (fe.getField().equals("correoElectronico")) {
                    return "Campo correoElectronico, no cumple con la estructura de un correo electrónico valido";
                }
                return "Campo " + fe.getField() + ": " + fe.getDefaultMessage();
            })
            .collect(Collectors.joining(". "));

        errors.put("idTx", idTx);
        errors.put("error", mensajeErrores);

        return ResponseEntity.badRequest().body(errors);
    }
}
