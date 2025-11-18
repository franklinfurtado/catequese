package co.ao.sigp.catequese.domain.validator;

import co.ao.sigp.catequese.domain.exception.ValidationException;
import co.ao.sigp.catequese.domain.model.CatequeseCatecumeno;
import co.ao.sigp.catequese.domain.model.CatequeseCatecumenoSacramento;
import co.ao.sigp.catequese.domain.model.CatequeseSacramento;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/**
 * Validador de Sacramentos
 * Valida regras relacionadas a sacramentos de catecumenos
 */
@Component
@Slf4j
public class SacramentoValidator {

    private static final String BAPTISMO = "Baptismo";
    private static final String EUCARISTIA = "Eucaristia";
    private static final String CRISMA = "Crisma";
    private static final String MATRIMONIO = "Matrimônio";

    /**
     * Valida se catecumeno pode receber sacramento
     */
    public void validarRecepcaoSacramento(CatequeseCatecumeno catecumeno, 
                                          CatequeseSacramento sacramento) {
        log.debug("Validando recepção de sacramento {} para catecumeno {}", 
                  sacramento.getNome(), catecumeno.getCodigoCatecumeno());

        // Validar idade mínima
        validarIdadeMinimaSacramento(catecumeno, sacramento);

        // Validar sacramentos anteriores obrigatórios
        validarSacramentosAnteriores(catecumeno, sacramento);

        // Validar se já recebeu o sacramento
        validarSacramentoJaRecebido(catecumeno, sacramento);
    }

    /**
     * Valida idade mínima para sacramento
     */
    private void validarIdadeMinimaSacramento(CatequeseCatecumeno catecumeno, 
                                              CatequeseSacramento sacramento) {
        LocalDate dataNascimento = catecumeno.getIdDadosPessoais().getDataNascimento();
        if (dataNascimento == null) {
            throw new ValidationException("Data de nascimento é obrigatória para validação de sacramento");
        }

        int idade = LocalDate.now().getYear() - dataNascimento.getYear();

        switch (sacramento.getNome()) {
            case BAPTISMO:
                // Sem idade mínima
                break;
            case EUCARISTIA:
                if (idade < 7) {
                    throw new ValidationException("Idade mínima para Eucaristia é 7 anos");
                }
                break;
            case CRISMA:
                if (idade < 12) {
                    throw new ValidationException("Idade mínima para Crisma é 12 anos");
                }
                break;
            case MATRIMONIO:
                if (idade < 18) {
                    throw new ValidationException("Idade mínima para Matrimônio é 18 anos");
                }
                break;
        }
    }

    /**
     * Valida sacramentos anteriores obrigatórios
     */
    private void validarSacramentosAnteriores(CatequeseCatecumeno catecumeno, 
                                              CatequeseSacramento sacramento) {
        List<CatequeseCatecumenoSacramento> sacramentosRecebidos = 
            catecumeno.getSacramentos();

        switch (sacramento.getNome()) {
            case EUCARISTIA:
                if (!possuiSacramento(sacramentosRecebidos, BAPTISMO)) {
                    throw new ValidationException("Catecumeno deve ter recebido o Baptismo antes da Eucaristia");
                }
                break;
            case CRISMA:
                if (!possuiSacramento(sacramentosRecebidos, BAPTISMO)) {
                    throw new ValidationException("Catecumeno deve ter recebido o Baptismo antes da Crisma");
                }
                if (!possuiSacramento(sacramentosRecebidos, EUCARISTIA)) {
                    throw new ValidationException("Catecumeno deve ter recebido a Eucaristia antes da Crisma");
                }
                break;
            case MATRIMONIO:
                if (!possuiSacramento(sacramentosRecebidos, BAPTISMO)) {
                    throw new ValidationException("Catecumeno deve ter recebido o Baptismo antes do Matrimônio");
                }
                break;
        }
    }

    /**
     * Valida se já recebeu o sacramento
     */
    private void validarSacramentoJaRecebido(CatequeseCatecumeno catecumeno, 
                                             CatequeseSacramento sacramento) {
        if (possuiSacramento(catecumeno.getSacramentos(), sacramento.getNome())) {
            throw new ValidationException("Catecumeno já recebeu o sacramento de " + sacramento.getNome());
        }
    }

    /**
     * Verifica se catecumeno possui sacramento
     */
    private boolean possuiSacramento(List<CatequeseCatecumenoSacramento> sacramentos, 
                                     String nomeSacramento) {
        return sacramentos.stream()
            .anyMatch(cs -> cs.getIdSacramento().getNome().equals(nomeSacramento));
    }

    /**
     * Valida data de recepção do sacramento
     */
    public void validarDataRecepcao(LocalDate dataRecepcao, 
                                    LocalDate dataNascimento) {
        if (dataRecepcao == null) {
            throw new ValidationException("Data de recepção do sacramento é obrigatória");
        }

        if (dataRecepcao.isAfter(LocalDate.now())) {
            throw new ValidationException("Data de recepção não pode ser futura");
        }

        if (dataRecepcao.isBefore(dataNascimento)) {
            throw new ValidationException("Data de recepção não pode ser anterior à data de nascimento");
        }
    }
}
