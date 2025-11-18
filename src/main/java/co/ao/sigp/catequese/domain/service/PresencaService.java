package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.model.CatequesePresenca;
import co.ao.sigp.catequese.domain.repository.PresencaRepository;
import co.ao.sigp.catequese.domain.exception.BusinessException;
import co.ao.sigp.catequese.domain.exception.EntityNotFoundException;
import co.ao.sigp.catequese.domain.model.enums.EstadoDeRegisto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@Slf4j
public class PresencaService {
    
    @Autowired
    private PresencaRepository repository;
    
    public CatequesePresenca registrar(CatequesePresenca presenca) {
        log.info("Registrando presença para catecumeno ID: {} na data: {}", 
            presenca.getIdCatecumeno().getId(), presenca.getDataAula());
        
        if (presenca.isNovoRegisto()) {
            validarDuplicatas(presenca);
            presenca.prepararNovoRegisto();
        } else {
            presenca.prepararEditarRegisto();
        }
        
        validarData(presenca);
        validarTurma(presenca);
        
        return repository.save(presenca);
    }
    
    public List<CatequesePresenca> registrarLote(List<CatequesePresenca> presencas) {
        log.info("Registrando lote de {} presenças", presencas.size());
        
        presencas.forEach(p -> {
            if (p.isNovoRegisto()) {
                p.prepararNovoRegisto();
            }
        });
        
        return repository.saveAll(presencas);
    }
    
    @Transactional(readOnly = true)
    public Page<CatequesePresenca> listarAtivas(Pageable pageable) {
        log.debug("Listando presenças ativas - Página: {}", pageable.getPageNumber());
        return repository.findAllAtivas(pageable);
    }
    
    @Transactional(readOnly = true)
    public List<CatequesePresenca> listarPorCatecumeno(Integer catecumenoId) {
        log.debug("Listando presenças do catecumeno ID: {}", catecumenoId);
        return repository.findByCatecumeno(catecumenoId);
    }
    
    @Transactional(readOnly = true)
    public List<CatequesePresenca> listarPorTurma(Integer turmaId) {
        log.debug("Listando presenças da turma ID: {}", turmaId);
        return repository.findByTurma(turmaId);
    }
    
    @Transactional(readOnly = true)
    public List<CatequesePresenca> listarPorTurmaEData(Integer turmaId, LocalDate data) {
        log.debug("Listando presenças da turma ID: {} na data: {}", turmaId, data);
        return repository.findByTurmaAndData(turmaId, data);
    }
    
    @Transactional(readOnly = true)
    public List<CatequesePresenca> listarPorCatecumenoPeriodo(
            Integer catecumenoId, LocalDate inicio, LocalDate fim) {
        log.debug("Listando presenças do catecumeno ID: {} entre {} e {}", 
            catecumenoId, inicio, fim);
        return repository.findByCatecumenoAndPeriodo(catecumenoId, inicio, fim);
    }
    
    @Transactional(readOnly = true)
    public Optional<CatequesePresenca> buscarPorId(Integer id) {
        log.debug("Buscando presença por ID: {}", id);
        return repository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public Double calcularPercentualPresenca(Integer catecumenoId, LocalDate inicio, LocalDate fim) {
        log.debug("Calculando percentual de presença do catecumeno ID: {}", catecumenoId);
        
        List<CatequesePresenca> presencas = listarPorCatecumenoPeriodo(catecumenoId, inicio, fim);
        
        if (presencas.isEmpty()) {
            return 0.0;
        }
        
        long presentes = presencas.stream()
            .filter(p -> "PRESENTE".equalsIgnoreCase(p.getTipoPresenca()))
            .count();
        
        return (presentes * 100.0) / presencas.size();
    }
    
    public void remover(Integer id) {
        log.info("Removendo presença ID: {}", id);
        CatequesePresenca presenca = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Presença não encontrada com ID: " + id));
        
        presenca.apagar(EstadoDeRegisto.APAGADO);
        repository.save(presenca);
    }
    
    public void recuperar(Integer id) {
        log.info("Recuperando presença ID: {}", id);
        CatequesePresenca presenca = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Presença não encontrada com ID: " + id));
        
        presenca.recuperar();
        repository.save(presenca);
    }
    
    private void validarDuplicatas(CatequesePresenca presenca) {
        var existente = repository.findByCatecumenoAndTurmaAndData(
            presenca.getIdCatecumeno().getId(),
            presenca.getIdTurmaCatequese().getId(),
            presenca.getDataAula()
        );
        
        if (existente.isPresent()) {
            log.warn("Presença duplicada para catecumeno ID: {} na data: {}", 
                presenca.getIdCatecumeno().getId(), presenca.getDataAula());
            throw new BusinessException("Já existe registro de presença para este catecumeno nesta data");
        }
    }
    
    private void validarData(CatequesePresenca presenca) {
        if (presenca.getDataAula() == null) {
            throw new BusinessException("Data da aula é obrigatória");
        }
        
        if (presenca.getDataAula().isAfter(LocalDate.now())) {
            throw new BusinessException("Não é possível registrar presença para data futura");
        }
    }
    
    private void validarTurma(CatequesePresenca presenca) {
        if (presenca.getIdTurmaCatequese() == null) {
            throw new BusinessException("Turma é obrigatória");
        }
        
        if (presenca.getIdCatecumeno() == null) {
            throw new BusinessException("Catecumeno é obrigatório");
        }
    }
}
