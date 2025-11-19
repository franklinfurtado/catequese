package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.exception.BusinessException;
import co.ao.sigp.catequese.domain.exception.EntityNotFoundException;
import co.ao.sigp.catequese.domain.model.CatequeseHorarioCatequese;
import co.ao.sigp.catequese.domain.repository.HorarioCatequeseRepository;
import co.ao.sigp.catequese.domain.validator.HorarioValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

/**
 * Service para gestão de Horários de Catequese
 */
@Service
@Transactional
@Slf4j
public class HorarioCatequeseService {

    @Autowired
    private HorarioCatequeseRepository repository;

    @Autowired
    private HorarioValidator horarioValidator;

    /**
     * Salvar horário
     */
    public CatequeseHorarioCatequese salvar(CatequeseHorarioCatequese horario) {
        log.info("Salvando horário: {} - {}", horario.getHoraInicio(), horario.getHoraFim());
        
        // Validar dados obrigatórios
        validarDadosObrigatorios(horario);
        
        // Validar horários
        horarioValidator.validar(horario);
        
        // Validar conflitos
        if (horario.getId() == null) {
            validarConflitoHorario(horario);
        }
        
        return repository.save(horario);
    }

    /**
     * Buscar por ID
     */
    @Transactional(readOnly = true)
    public Optional<CatequeseHorarioCatequese> buscarPorId(Integer id) {
        log.debug("Buscando horário por ID: {}", id);
        return repository.findById(id);
    }

    /**
     * Listar todos ativos com paginação
     */
    @Transactional(readOnly = true)
    public Page<CatequeseHorarioCatequese> listarAtivos(Pageable pageable) {
        log.debug("Listando horários ativos");
        return repository.findAllAtivos(pageable);
    }

    /**
     * Buscar por dia da semana
     */
    @Transactional(readOnly = true)
    public List<CatequeseHorarioCatequese> buscarPorDiaSemana(String diaSemana) {
        log.debug("Buscando horários do dia: {}", diaSemana);
        return repository.findByDiaSemana(diaSemana);
    }

    /**
     * Buscar por período
     */
    @Transactional(readOnly = true)
    public List<CatequeseHorarioCatequese> buscarPorPeriodo(String periodo) {
        log.debug("Buscando horários do período: {}", periodo);
        return repository.findByPeriodo(periodo);
    }

    /**
     * Listar todos ativos
     */
    @Transactional(readOnly = true)
    public List<CatequeseHorarioCatequese> listarTodosAtivos() {
        log.debug("Listando todos horários ativos");
        return repository.findAll().stream()
                .filter(h -> h.getRemovido() == 0)
                .toList();
    }

    /**
     * Remover horário (soft delete)
     */
    public void remover(Integer id) {
        log.info("Removendo horário ID: {}", id);
        
        CatequeseHorarioCatequese horario = buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException("Horário não encontrado"));
        
        horario.setRemovido((byte) 1);
        repository.save(horario);
    }

    /**
     * Recuperar horário removido
     */
    public void recuperar(Integer id) {
        log.info("Recuperando horário ID: {}", id);
        
        CatequeseHorarioCatequese horario = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Horário não encontrado"));
        
        horario.setRemovido((byte) 0);
        repository.save(horario);
    }

    /**
     * Validar dados obrigatórios
     */
    private void validarDadosObrigatorios(CatequeseHorarioCatequese horario) {
        if (horario.getDiaSemana() == null || horario.getDiaSemana().trim().isEmpty()) {
            throw new BusinessException("Dia da semana é obrigatório");
        }
        if (horario.getHoraInicio() == null) {
            throw new BusinessException("Hora de início é obrigatória");
        }
        if (horario.getHoraFim() == null) {
            throw new BusinessException("Hora de fim é obrigatória");
        }
    }

    /**
     * Validar conflito de horário
     */
    private void validarConflitoHorario(CatequeseHorarioCatequese horario) {
        List<CatequeseHorarioCatequese> horariosMesmoDia = 
                repository.findByDiaSemana(horario.getDiaSemana());
        
        for (CatequeseHorarioCatequese existente : horariosMesmoDia) {
            if (horariosConflitam(horario, existente)) {
                throw new BusinessException(String.format(
                        "Conflito de horário com: %s - %s às %s-%s",
                        existente.getDiaSemana(),
                        existente.getPeriodo(),
                        existente.getHoraInicio(),
                        existente.getHoraFim()));
            }
        }
    }

    /**
     * Verificar se horários conflitam
     */
    private boolean horariosConflitam(CatequeseHorarioCatequese h1, CatequeseHorarioCatequese h2) {
        LocalTime inicio1 = h1.getHoraInicio();
        LocalTime fim1 = h1.getHoraFim();
        LocalTime inicio2 = h2.getHoraInicio();
        LocalTime fim2 = h2.getHoraFim();
        
        return (inicio1.isBefore(fim2) && fim1.isAfter(inicio2)) ||
               (inicio2.isBefore(fim1) && fim2.isAfter(inicio1));
    }
}
