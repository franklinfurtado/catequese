package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.model.CatequeseTurmaCatequese;
import co.ao.sigp.catequese.domain.repository.TurmaRepository;
import co.ao.sigp.catequese.domain.exception.BusinessException;
import co.ao.sigp.catequese.domain.exception.EntityNotFoundException;
import co.ao.sigp.catequese.domain.model.enums.EstadoDeRegisto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@Slf4j
public class TurmaService {
    
    @Autowired
    private TurmaRepository repository;
    
    public CatequeseTurmaCatequese salvar(CatequeseTurmaCatequese turma) {
        log.info("Salvando turma: {}", turma.getNomeTurma());
        
        if (turma.isNovoRegisto()) {
            validarDuplicatas(turma);
            turma.prepararNovoRegisto();
        } else {
            turma.prepararEditarRegisto();
        }
        
        validarCapacidade(turma);
        validarHorario(turma);
        validarCentroEtapa(turma);
        
        return repository.save(turma);
    }
    
    @Transactional(readOnly = true)
    public Page<CatequeseTurmaCatequese> listarAtivas(Pageable pageable) {
        log.debug("Listando turmas ativas - Página: {}", pageable.getPageNumber());
        return repository.findAllAtivas(pageable);
    }
    
    @Transactional(readOnly = true)
    public List<CatequeseTurmaCatequese> listarPorCentro(Integer centroId) {
        log.debug("Listando turmas por centro ID: {}", centroId);
        return repository.findByCentro(centroId);
    }
    
    @Transactional(readOnly = true)
    public List<CatequeseTurmaCatequese> listarPorEtapa(Integer etapaId) {
        log.debug("Listando turmas por etapa ID: {}", etapaId);
        return repository.findByEtapa(etapaId);
    }
    
    @Transactional(readOnly = true)
    public List<CatequeseTurmaCatequese> listarPorAnoLetivo(Integer anoLetivoId) {
        log.debug("Listando turmas por ano letivo ID: {}", anoLetivoId);
        return repository.findByAnoLetivo(anoLetivoId);
    }
    
    @Transactional(readOnly = true)
    public Optional<CatequeseTurmaCatequese> buscarPorId(Integer id) {
        log.debug("Buscando turma por ID: {}", id);
        return repository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public Long contarCatecumenosPorTurma(Integer turmaId) {
        log.debug("Contando catecumenos da turma ID: {}", turmaId);
        return repository.countCatecumenosByTurma(turmaId);
    }
    
    public void remover(Integer id) {
        log.info("Removendo turma ID: {}", id);
        CatequeseTurmaCatequese turma = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Turma não encontrada com ID: " + id));
        
        Long qtdCatecumenos = contarCatecumenosPorTurma(id);
        if (qtdCatecumenos > 0) {
            throw new BusinessException("Não é possível remover turma com catecumenos matriculados");
        }
        
        turma.apagar(EstadoDeRegisto.APAGADO);
        repository.save(turma);
    }
    
    public void recuperar(Integer id) {
        log.info("Recuperando turma ID: {}", id);
        CatequeseTurmaCatequese turma = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Turma não encontrada com ID: " + id));
        
        turma.recuperar();
        repository.save(turma);
    }
    
    private void validarDuplicatas(CatequeseTurmaCatequese turma) {
        var existente = repository.findByNomeAndCentroAndAnoLetivo(
            turma.getNomeTurma(),
            turma.getIdCentroCatequese().getId(),
            turma.getIdAnoLetivo().getId()
        );
        
        if (existente.isPresent()) {
            log.warn("Turma duplicada: {}", turma.getNomeTurma());
            throw new BusinessException("Já existe uma turma com este nome no centro e ano letivo");
        }
    }
    
    private void validarCapacidade(CatequeseTurmaCatequese turma) {
        if (turma.getCapacidadeMaxima() != null && turma.getCapacidadeMaxima() < 1) {
            throw new BusinessException("Capacidade máxima deve ser maior que zero");
        }
        
        if (turma.getCapacidadeMaxima() != null) {
            Long qtdCatecumenos = contarCatecumenosPorTurma(turma.getId());
            if (qtdCatecumenos > turma.getCapacidadeMaxima()) {
                throw new BusinessException("Capacidade máxima não pode ser menor que o número de catecumenos matriculados");
            }
        }
    }
    
    private void validarHorario(CatequeseTurmaCatequese turma) {
        if (turma.getIdHorarioCatequese() == null) {
            throw new BusinessException("Horário é obrigatório");
        }
    }
    
    private void validarCentroEtapa(CatequeseTurmaCatequese turma) {
        if (turma.getIdCentroCatequese() == null) {
            throw new BusinessException("Centro de catequese é obrigatório");
        }
        
        if (turma.getIdEtapaCatequese() == null) {
            throw new BusinessException("Etapa de catequese é obrigatória");
        }
        
        if (turma.getIdAnoLetivo() == null) {
            throw new BusinessException("Ano letivo é obrigatório");
        }
    }
}
