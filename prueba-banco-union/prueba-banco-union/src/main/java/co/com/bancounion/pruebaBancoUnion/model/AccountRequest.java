package co.com.bancounion.pruebaBancoUnion.model;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class AccountRequest {
	@NotNull(message = "contextTransaction es obligatorio")
    private UUID contextTransaction;

    @NotBlank(message = "idUser es obligatorio")
    @Size(max = 20, message = "idUser no puede superar los 20 caracteres")
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "idUser debe ser alfanumérico")
    private String idUser;
    @NotBlank(message = "bankCode es obligatorio")
    @Pattern(regexp = "^[0-9]+$", message = "bankCode debe ser numérico")
    private String bankCode;

    @NotBlank(message = "accountType es obligatorio")
    @Pattern(regexp = "AHO|COR|DEP", message = "accountType debe ser AHO, COR o DEP")
    private String accountType;

    @Size(min = 9, max = 17, message = "accountNumber debe tener entre 9 y 17 caracteres")
    @Pattern(regexp = "^[0-9]+$", message = "accountNumber solo permite números")
    private String accountNumber; 

    @Pattern(regexp = "^[0-9]{10}$", message = "phoneNumber debe tener 10 dígitos")
    private String phoneNumber; 

    @Size(max = 50, message = "alias no puede superar los 50 caracteres")
    private String alias; 

    @NotBlank(message = "titularTipoDocumento es obligatorio")
    @Pattern(regexp = "CC|TI|CE|NIT", message = "titularTipoDocumento debe ser CC, TI, CE o NIT")
    private String titularTipoDocumento;

    @NotBlank(message = "titularNumeroDocumento es obligatorio")
    @Pattern(regexp = "^[0-9]+$", message = "titularNumeroDocumento debe ser numérico")
    @Size(min = 5, max = 15, message = "titularNumeroDocumento debe tener entre 5 y 15 caracteres")
    private String titularNumeroDocumento;
}
