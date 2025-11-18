package co.ao.sigp.catequese.domain.exception;

/**
 * Exceção lançada quando uma validação de dados falha
 * 
 * @author SIGP-Catequese
 * @version 1.0
 */
public class ValidationException extends BusinessException {
    
    public ValidationException(String message) {
        super(message);
    }
    
    public ValidationException(String campo, String motivo) {
        super(String.format("Validação falhou no campo '%s': %s", campo, motivo));
    }
}
