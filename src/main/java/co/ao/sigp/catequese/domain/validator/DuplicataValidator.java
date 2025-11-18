package co.ao.sigp.catequese.domain.validator;

import co.ao.sigp.catequese.domain.exception.ValidationException;
import co.ao.sigp.catequese.domain.model.CatequeseCatecumeno;
import co.ao.sigp.catequese.domain.repository.CatecumenoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/**
 * Validador de Duplicatas
 * Detecta possíveis duplicatas de catecumenos e catequistas
 */
@Component
@Slf4j
public class DuplicataValidator {

    @Autowired
    private CatecumenoRepository catecumenoRepository;

    /**
     * Valida se não existe catecumeno duplicado
     */
    public void validar(CatequeseCatecumeno catecumeno) {
        log.debug("Validando duplicatas para catecumeno: {}", 
                  catecumeno.getIdDadosPessoais().getNomeCompleto());

        String nomeCompleto = catecumeno.getIdDadosPessoais().getNomeCompleto();
        LocalDate dataNascimento = catecumeno.getIdDadosPessoais().getDataNascimento();

        if (nomeCompleto == null || dataNascimento == null) {
            throw new ValidationException("Nome completo e data de nascimento são obrigatórios");
        }

        List<CatequeseCatecumeno> possiveisDuplicatas = 
            catecumenoRepository.findPossiveisDuplicatas(nomeCompleto, dataNascimento);

        if (!possiveisDuplicatas.isEmpty()) {
            StringBuilder mensagem = new StringBuilder();
            mensagem.append("Encontrados possíveis catecumenos duplicados:\n");
            
            for (CatequeseCatecumeno duplicata : possiveisDuplicatas) {
                mensagem.append(String.format("- Código: %s, Nome: %s, Data Nascimento: %s\n",
                    duplicata.getCodigoCatecumeno(),
                    duplicata.getIdDadosPessoais().getNomeCompleto(),
                    duplicata.getIdDadosPessoais().getDataNascimento()));
            }
            
            log.warn("Possíveis duplicatas encontradas: {}", mensagem);
            throw new ValidationException(mensagem.toString());
        }
    }

    /**
     * Valida similaridade de nomes
     */
    public List<CatequeseCatecumeno> buscarSimilares(String nome) {
        return catecumenoRepository.findByNomeContaining(nome);
    }
}
