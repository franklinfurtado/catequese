package co.ao.sigp.catequese.domain.validator;

import co.ao.sigp.catequese.domain.exception.ValidationException;
import co.ao.sigp.catequese.domain.model.CatequeseSalaCatequese;
import co.ao.sigp.catequese.domain.model.CatequeseTurmaCatequese;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Validador de Capacidade
 * Valida capacidade de salas e turmas
 */
@Component
@Slf4j
public class CapacidadeValidator {

    private static final int CAPACIDADE_MINIMA_SALA = 5;
    private static final int CAPACIDADE_MAXIMA_SALA = 100;
    private static final int CAPACIDADE_MINIMA_TURMA = 5;
    private static final int CAPACIDADE_MAXIMA_TURMA = 50;

    /**
     * Valida capacidade de sala
     */
    public void validarCapacidadeSala(Integer capacidade) {
        log.debug("Validando capacidade de sala: {}", capacidade);

        if (capacidade == null) {
            throw new ValidationException("Capacidade da sala é obrigatória");
        }

        if (capacidade < CAPACIDADE_MINIMA_SALA) {
            throw new ValidationException(
                String.format("Capacidade mínima da sala é %d alunos", CAPACIDADE_MINIMA_SALA)
            );
        }

        if (capacidade > CAPACIDADE_MAXIMA_SALA) {
            throw new ValidationException(
                String.format("Capacidade máxima da sala é %d alunos", CAPACIDADE_MAXIMA_SALA)
            );
        }
    }

    /**
     * Valida se turma excede capacidade da sala
     */
    public void validarTurmaEmSala(CatequeseTurmaCatequese turma, 
                                   CatequeseSalaCatequese sala) {
        log.debug("Validando turma {} em sala {}", turma.getNome(), sala.getNomeSala());

        Integer capacidadeTurma = turma.getNumeroMaximoAlunos();
        Integer capacidadeSala = sala.getCapacidade();

        if (capacidadeTurma > capacidadeSala) {
            throw new ValidationException(
                String.format("Capacidade da turma (%d) excede capacidade da sala (%d)",
                    capacidadeTurma, capacidadeSala)
            );
        }
    }

    /**
     * Valida capacidade de turma
     */
    public void validarCapacidadeTurma(Integer capacidade) {
        log.debug("Validando capacidade de turma: {}", capacidade);

        if (capacidade == null) {
            throw new ValidationException("Capacidade da turma é obrigatória");
        }

        if (capacidade < CAPACIDADE_MINIMA_TURMA) {
            throw new ValidationException(
                String.format("Capacidade mínima da turma é %d alunos", CAPACIDADE_MINIMA_TURMA)
            );
        }

        if (capacidade > CAPACIDADE_MAXIMA_TURMA) {
            throw new ValidationException(
                String.format("Capacidade máxima da turma é %d alunos", CAPACIDADE_MAXIMA_TURMA)
            );
        }
    }

    /**
     * Valida se turma está cheia
     */
    public void validarVagasDisponiveis(CatequeseTurmaCatequese turma) {
        log.debug("Validando vagas disponíveis para turma: {}", turma.getNome());

        int alunosMatriculados = turma.getCatecumenos() != null ? 
                                 turma.getCatecumenos().size() : 0;
        int capacidadeMaxima = turma.getNumeroMaximoAlunos();

        if (alunosMatriculados >= capacidadeMaxima) {
            throw new ValidationException(
                String.format("Turma '%s' está com capacidade máxima (%d/%d alunos)",
                    turma.getNome(), alunosMatriculados, capacidadeMaxima)
            );
        }
    }

    /**
     * Calcula percentual de ocupação
     */
    public double calcularPercentualOcupacao(int alunosMatriculados, int capacidadeMaxima) {
        if (capacidadeMaxima == 0) {
            return 0;
        }
        return (alunosMatriculados * 100.0) / capacidadeMaxima;
    }

    /**
     * Verifica se turma está com ocupação crítica (> 90%)
     */
    public boolean isOcupacaoCritica(CatequeseTurmaCatequese turma) {
        int alunosMatriculados = turma.getCatecumenos() != null ? 
                                 turma.getCatecumenos().size() : 0;
        double percentual = calcularPercentualOcupacao(
            alunosMatriculados, 
            turma.getNumeroMaximoAlunos()
        );
        return percentual > 90;
    }

    /**
     * Valida número mínimo de alunos para abertura de turma
     */
    public void validarNumeroMinimoAlunos(CatequeseTurmaCatequese turma) {
        int alunosMatriculados = turma.getCatecumenos() != null ? 
                                 turma.getCatecumenos().size() : 0;

        if (alunosMatriculados < CAPACIDADE_MINIMA_TURMA) {
            throw new ValidationException(
                String.format("Turma deve ter no mínimo %d alunos matriculados. Atual: %d",
                    CAPACIDADE_MINIMA_TURMA, alunosMatriculados)
            );
        }
    }
}
