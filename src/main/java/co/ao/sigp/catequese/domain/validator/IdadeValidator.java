package co.ao.sigp.catequese.domain.validator;

import co.ao.sigp.catequese.domain.exception.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Period;

/**
 * Validador de Idade
 * Valida idades mínimas e máximas para catequese
 */
@Component
@Slf4j
public class IdadeValidator {

    private static final int IDADE_MINIMA_CATECUMENO = 7;
    private static final int IDADE_MAXIMA_CATECUMENO = 100;
    private static final int IDADE_MINIMA_CATEQUISTA = 16;
    private static final int IDADE_MAXIMA_CATEQUISTA = 80;

    /**
     * Valida idade de catecumeno
     */
    public void validarIdadeCatecumeno(LocalDate dataNascimento) {
        log.debug("Validando idade de catecumeno com data nascimento: {}", dataNascimento);

        if (dataNascimento == null) {
            throw new ValidationException("Data de nascimento é obrigatória");
        }

        int idade = calcularIdade(dataNascimento);

        if (idade < IDADE_MINIMA_CATECUMENO) {
            throw new ValidationException(
                String.format("Idade mínima para catecumeno é %d anos. Idade atual: %d anos",
                    IDADE_MINIMA_CATECUMENO, idade)
            );
        }

        if (idade > IDADE_MAXIMA_CATECUMENO) {
            throw new ValidationException(
                String.format("Idade máxima para catecumeno é %d anos. Idade atual: %d anos",
                    IDADE_MAXIMA_CATECUMENO, idade)
            );
        }
    }

    /**
     * Valida idade de catequista
     */
    public void validarIdadeCatequista(LocalDate dataNascimento) {
        log.debug("Validando idade de catequista com data nascimento: {}", dataNascimento);

        if (dataNascimento == null) {
            throw new ValidationException("Data de nascimento é obrigatória");
        }

        int idade = calcularIdade(dataNascimento);

        if (idade < IDADE_MINIMA_CATEQUISTA) {
            throw new ValidationException(
                String.format("Idade mínima para catequista é %d anos. Idade atual: %d anos",
                    IDADE_MINIMA_CATEQUISTA, idade)
            );
        }

        if (idade > IDADE_MAXIMA_CATEQUISTA) {
            throw new ValidationException(
                String.format("Idade máxima para catequista é %d anos. Idade atual: %d anos",
                    IDADE_MAXIMA_CATEQUISTA, idade)
            );
        }
    }

    /**
     * Valida se data de nascimento não é futura
     */
    public void validarDataNascimento(LocalDate dataNascimento) {
        if (dataNascimento == null) {
            throw new ValidationException("Data de nascimento é obrigatória");
        }

        if (dataNascimento.isAfter(LocalDate.now())) {
            throw new ValidationException("Data de nascimento não pode ser futura");
        }

        if (dataNascimento.isBefore(LocalDate.now().minusYears(120))) {
            throw new ValidationException("Data de nascimento inválida (muito antiga)");
        }
    }

    /**
     * Calcula idade em anos
     */
    public int calcularIdade(LocalDate dataNascimento) {
        if (dataNascimento == null) {
            throw new ValidationException("Data de nascimento é obrigatória");
        }
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }

    /**
     * Valida idade mínima para etapa específica
     */
    public void validarIdadeParaEtapa(LocalDate dataNascimento, String etapa) {
        int idade = calcularIdade(dataNascimento);

        switch (etapa) {
            case "Pré Catecumenado":
                if (idade < 6 || idade > 7) {
                    throw new ValidationException("Idade para Pré Catecumenado: 6-7 anos");
                }
                break;
            case "1º Catecumenado":
                if (idade < 8 || idade > 9) {
                    throw new ValidationException("Idade para 1º Catecumenado: 8-9 anos");
                }
                break;
            case "2º Catecumenado":
                if (idade < 10 || idade > 11) {
                    throw new ValidationException("Idade para 2º Catecumenado: 10-11 anos");
                }
                break;
            case "3º Catecumenado":
                if (idade < 12 || idade > 13) {
                    throw new ValidationException("Idade para 3º Catecumenado: 12-13 anos");
                }
                break;
            case "1º Crisma":
                if (idade < 14 || idade > 15) {
                    throw new ValidationException("Idade para 1º Crisma: 14-15 anos");
                }
                break;
            case "2º Crisma":
                if (idade < 16 || idade > 17) {
                    throw new ValidationException("Idade para 2º Crisma: 16-17 anos");
                }
                break;
            case "Intensivo":
                if (idade < 18) {
                    throw new ValidationException("Idade mínima para Intensivo: 18 anos");
                }
                break;
            case "Matrimônio":
                if (idade < 18) {
                    throw new ValidationException("Idade mínima para Matrimônio: 18 anos");
                }
                break;
            default:
                log.warn("Etapa não reconhecida para validação de idade: {}", etapa);
        }
    }

    /**
     * Verifica se é menor de idade
     */
    public boolean isMenorDeIdade(LocalDate dataNascimento) {
        return calcularIdade(dataNascimento) < 18;
    }
}
