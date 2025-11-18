package co.ao.sigp.catequese.domain.exception;

/**
 * Exceção lançada quando uma entidade não é encontrada
 * 
 * @author SIGP-Catequese
 * @version 1.0
 */
public class EntityNotFoundException extends BusinessException {
    
    public EntityNotFoundException(String message) {
        super(message);
    }
    
    public EntityNotFoundException(String entidade, Integer id) {
        super(String.format("%s com ID %d não encontrado(a)", entidade, id));
    }
    
    public EntityNotFoundException(String entidade, String identificador) {
        super(String.format("%s '%s' não encontrado(a)", entidade, identificador));
    }
}
