package co.ao.sigp.catequese.domain.exception;

/**
 * Exceção lançada quando é detectada uma entidade duplicada
 * 
 * @author SIGP-Catequese
 * @version 1.0
 */
public class DuplicateEntityException extends BusinessException {
    
    public DuplicateEntityException(String message) {
        super(message);
    }
    
    public DuplicateEntityException(String entidade, String campo, String valor) {
        super(String.format("Já existe %s com %s '%s'", entidade, campo, valor));
    }
}
