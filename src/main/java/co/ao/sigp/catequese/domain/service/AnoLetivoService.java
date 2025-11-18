package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.model.CatequeseAnoLetivo;
import co.ao.sigp.catequese.domain.repository.AnoLetivoRepository;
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
public class AnoLetivoService {
    
    @Autowired
    private AnoLetivoRepository repository;
    
    public CatequeseAnoLetivo salvar(CatequeseAnoLetivo anoLetivo) {
        log.info("Salvando ano letivo: {}", anoLetivo.getDescricao());
        
        if (anoLetivo.isNovoRegisto()) {
            validarDuplicatas(anoLetivo);
            anoLetivo.prepararNovoRegisto();
        } else {
            anoLetivo.prepararEditarRegisto();
        }
        
        validarDatas(anoLetivo);
        validarPeriodoInscricao(anoLetivo);
        
        return repository.save(anoLetivo);
    }
    
    public CatequeseAnoLetivo ativar(Integer id) {
        log.info("Ativando ano letivo ID: {}", id);
        
        // Desativar todos os anos letivos ativos
        List<CatequeseAnoLetivo> ativos = repository.findAtivos();
        ativos.forEach(ano -> {
            ano.setAtivo(0);
            repository.save(ano);
        });
        
        // Ativar o ano letivo selecionado
        CatequeseAnoLetivo anoLetivo = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Ano letivo não encontrado com ID: " + id));
        
        anoLetivo.setAtivo(1);
        anoLetivo.prepararEditarRegisto();
        
        return repository.save(anoLetivo);
    }
    
    @Transactional(readOnly = true)
    public Page<CatequeseAnoLetivo> listarTodos(Pageable pageable) {
        log.debug("Listando todos os anos letivos - Página: {}", pageable.getPageNumber());
        return repository.findAll(pageable);
    }
    
    @Transactional(readOnly = true)
    public Optional<CatequeseAnoLetivo> buscarAnoAtivo() {
        log.debug("Buscando ano letivo ativo");
        return repository.findAnoAtivo();
    }
    
    @Transactional(readOnly = true)
    public List<CatequeseAnoLetivo> listarAtivos() {
        log.debug("Listando anos letivos ativos");
        return repository.findAtivos();
    }
    
    @Transactional(readOnly = true)
    public Optional<CatequeseAnoLetivo> buscarPorId(Integer id) {
        log.debug("Buscando ano letivo por ID: {}", id);
        return repository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public boolean isPeriodoInscricoesAberto() {
        Optional<CatequeseAnoLetivo> anoAtivo = buscarAnoAtivo();
        
        if (anoAtivo.isEmpty()) {
            return false;
        }
        
        CatequeseAnoLetivo ano = anoAtivo.get();
        LocalDate hoje = LocalDate.now();
        
        return !hoje.isBefore(ano.getDataInicioInscricoes()) && 
               !hoje.isAfter(ano.getDataFimInscricoes());
    }
    
    public void remover(Integer id) {
        log.info("Removendo ano letivo ID: {}", id);
        CatequeseAnoLetivo anoLetivo = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Ano letivo não encontrado com ID: " + id));
        
        if (anoLetivo.getAtivo() == 1) {
            throw new BusinessException("Não é possível remover o ano letivo ativo");
        }
        
        anoLetivo.apagar(EstadoDeRegisto.APAGADO);
        repository.save(anoLetivo);
    }
    
    public void recuperar(Integer id) {
        log.info("Recuperando ano letivo ID: {}", id);
        CatequeseAnoLetivo anoLetivo = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Ano letivo não encontrado com ID: " + id));
        
        anoLetivo.recuperar();
        repository.save(anoLetivo);
    }
    
    private void validarDuplicatas(CatequeseAnoLetivo anoLetivo) {
        var existente = repository.findByDescricao(anoLetivo.getDescricao());
        
        if (existente.isPresent()) {
            log.warn("Ano letivo duplicado: {}", anoLetivo.getDescricao());
            throw new BusinessException("Já existe um ano letivo com esta descrição");
        }
    }
    
    private void validarDatas(CatequeseAnoLetivo anoLetivo) {
        if (anoLetivo.getDataInicio() == null) {
            throw new BusinessException("Data de início é obrigatória");
        }
        
        if (anoLetivo.getDataFim() == null) {
            throw new BusinessException("Data de fim é obrigatória");
        }
        
        if (anoLetivo.getDataFim().isBefore(anoLetivo.getDataInicio())) {
            throw new BusinessException("Data de fim deve ser posterior à data de início");
        }
    }
    
    private void validarPeriodoInscricao(CatequeseAnoLetivo anoLetivo) {
        if (anoLetivo.getDataInicioInscricoes() == null) {
            throw new BusinessException("Data de início das inscrições é obrigatória");
        }
        
        if (anoLetivo.getDataFimInscricoes() == null) {
            throw new BusinessException("Data de fim das inscrições é obrigatória");
        }
        
        if (anoLetivo.getDataFimInscricoes().isBefore(anoLetivo.getDataInicioInscricoes())) {
            throw new BusinessException("Data de fim das inscrições deve ser posterior à data de início");
        }
        
        if (anoLetivo.getDataInicioInscricoes().isBefore(anoLetivo.getDataInicio())) {
            throw new BusinessException("Inscrições devem iniciar dentro do período do ano letivo");
        }
        
        if (anoLetivo.getDataFimInscricoes().isAfter(anoLetivo.getDataFim())) {
            throw new BusinessException("Inscrições devem terminar dentro do período do ano letivo");
        }
    }
}
