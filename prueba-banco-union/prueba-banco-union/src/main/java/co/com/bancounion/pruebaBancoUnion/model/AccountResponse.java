package co.com.bancounion.pruebaBancoUnion.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;

public class AccountResponse {
	
	@NotBlank(message = "transactionId no puede ser nulo o vacío")
    private UUID transactionId;

    @NotBlank(message = "status es obligatorio")
    private String status; 

    private String message;

    private LocalDateTime timestamp = LocalDateTime.now();

    private String errorCode; 

    private AccountInfo accountInfo; 

   
    public static class AccountInfo {
        private String bankCode;
        private String accountType;
        private String accountNumber;
        private String alias;

        
        public String getBankCode() { return bankCode; }
        public void setBankCode(String bankCode) { this.bankCode = bankCode; }

        public String getAccountType() { return accountType; }
        public void setAccountType(String accountType) { this.accountType = accountType; }

        public String getAccountNumber() { return accountNumber; }
        public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

        public String getAlias() { return alias; }
        public void setAlias(String alias) { this.alias = alias; }
    }

    
    public UUID getTransactionId() { return transactionId; }
    public void setTransactionId(UUID transactionId) { this.transactionId = transactionId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getErrorCode() { return errorCode; }
    public void setErrorCode(String errorCode) { this.errorCode = errorCode; }

    public AccountInfo getAccountInfo() { return accountInfo; }
    public void setAccountInfo(AccountInfo accountInfo) { this.accountInfo = accountInfo; }

}
