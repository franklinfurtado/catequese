package co.ao.sigp.catequese.domain.validator;

import co.ao.sigp.catequese.domain.exception.ValidationException;
import co.ao.sigp.catequese.domain.model.CatequeseHorarioCatequese;
import co.ao.sigp.catequese.domain.model.CatequeseTurmaCatequese;
import co.ao.sigp.catequese.domain.repository.TurmaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

/**
 * Validador de Horários
 * Valida conflitos de horários e disponibilidade
 */
@Component
@Slf4j
public class HorarioValidator {

    @Autowired
    private TurmaRepository turmaRepository;

    /**
     * Valida se horário está disponível para nova turma
     */
    public void validarDisponibilidade(CatequeseHorarioCatequese horario,
                                       Integer idSala,
                                       Integer idAnoLetivo) {
        log.debug("Validando disponibilidade de horário: {} às {}", 
                  horario.getDiaSemana(), horario.getHoraInicio());

        // Buscar turmas que usam mesmo horário, sala e ano letivo
        List<CatequeseTurmaCatequese> turmasConflitantes = 
            turmaRepository.findByHorarioESala(
                horario.getId(),
                idSala,
                idAnoLetivo
            );

        if (!turmasConflitantes.isEmpty()) {
            StringBuilder mensagem = new StringBuilder();
            mensagem.append("Conflito de horário detectado. Turmas existentes:\n");
            
            for (CatequeseTurmaCatequese turma : turmasConflitantes) {
                mensagem.append(String.format("- %s (%s)\n",
                    turma.getNome(),
                    turma.getIdHorario().getDiaSemana()));
            }
            
            throw new ValidationException(mensagem.toString());
        }
    }

    /**
     * Valida conflito de horário para catequista
     */
    public void validarConflitoCatequista(Integer idCatequista,
                                          CatequeseHorarioCatequese novoHorario,
                                          Integer idAnoLetivo) {
        log.debug("Validando conflito de horário para catequista ID: {}", idCatequista);

        List<CatequeseTurmaCatequese> turmasCatequista = 
            turmaRepository.findByCatequistalId(idCatequista, idAnoLetivo);

        for (CatequeseTurmaCatequese turma : turmasCatequista) {
            CatequeseHorarioCatequese horarioExistente = turma.getIdHorario();
            
            if (existeConflito(horarioExistente, novoHorario)) {
                throw new ValidationException(
                    String.format("Catequista já possui turma '%s' no horário conflitante", 
                                turma.getNome())
                );
            }
        }
    }

    /**
     * Verifica se existe conflito entre dois horários
     */
    private boolean existeConflito(CatequeseHorarioCatequese h1, 
                                   CatequeseHorarioCatequese h2) {
        // Mesmo dia da semana
        if (!h1.getDiaSemana().equals(h2.getDiaSemana())) {
            return false;
        }

        // Verificar sobreposição de horários
        LocalTime inicio1 = h1.getHoraInicio();
        LocalTime fim1 = h1.getHoraFim();
        LocalTime inicio2 = h2.getHoraInicio();
        LocalTime fim2 = h2.getHoraFim();

        // h1 começa antes de h2 terminar E h1 termina depois de h2 começar
        return inicio1.isBefore(fim2) && fim1.isAfter(inicio2);
    }

    /**
     * Valida se horário é válido (hora fim > hora início)
     */
    public void validarHorario(LocalTime horaInicio, LocalTime horaFim) {
        if (horaInicio == null || horaFim == null) {
            throw new ValidationException("Hora de início e fim são obrigatórias");
        }

        if (!horaFim.isAfter(horaInicio)) {
            throw new ValidationException("Hora de término deve ser posterior à hora de início");
        }

        // Validar duração mínima (30 minutos)
        long duracaoMinutos = java.time.Duration.between(horaInicio, horaFim).toMinutes();
        if (duracaoMinutos < 30) {
            throw new ValidationException("Duração mínima da aula é 30 minutos");
        }

        // Validar duração máxima (3 horas)
        if (duracaoMinutos > 180) {
            throw new ValidationException("Duração máxima da aula é 3 horas");
        }
    }

    /**
     * Valida dia da semana
     */
    public void validarDiaSemana(String diaSemana) {
        if (diaSemana == null || diaSemana.trim().isEmpty()) {
            throw new ValidationException("Dia da semana é obrigatório");
        }

        try {
            DayOfWeek.valueOf(diaSemana.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ValidationException("Dia da semana inválido: " + diaSemana);
        }
    }
}
