package co.ao.sigp.catequese.domain.exception;

/**
 * Exceção base para todas as exceções de negócio do sistema
 * 
 * @author SIGP-Catequese
 * @version 1.0
 */
public class BusinessException extends RuntimeException {
    
    public BusinessException(String message) {
        super(message);
    }
    
    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
