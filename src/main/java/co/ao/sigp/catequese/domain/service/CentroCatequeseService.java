package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.model.CatequeseCentroCatequese;
import co.ao.sigp.catequese.domain.repository.CentroCatequeseRepository;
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
public class CentroCatequeseService {
    
    @Autowired
    private CentroCatequeseRepository repository;
    
    public CatequeseCentroCatequese salvar(CatequeseCentroCatequese centro) {
        log.info("Salvando centro de catequese: {}", centro.getNomeCentro());
        
        if (centro.isNovoRegisto()) {
            validarDuplicatas(centro);
            centro.prepararNovoRegisto();
        } else {
            centro.prepararEditarRegisto();
        }
        
        validarDadosObrigatorios(centro);
        
        return repository.save(centro);
    }
    
    @Transactional(readOnly = true)
    public Page<CatequeseCentroCatequese> listarAtivos(Pageable pageable) {
        log.debug("Listando centros ativos - Página: {}", pageable.getPageNumber());
        return repository.findAllAtivos(pageable);
    }
    
    @Transactional(readOnly = true)
    public List<CatequeseCentroCatequese> listarTodosAtivos() {
        log.debug("Listando todos os centros ativos");
        return repository.findAllAtivosList();
    }
    
    @Transactional(readOnly = true)
    public List<CatequeseCentroCatequese> buscarPorNome(String nome) {
        log.debug("Buscando centros por nome: {}", nome);
        return repository.findByNomeContaining(nome);
    }
    
    @Transactional(readOnly = true)
    public Optional<CatequeseCentroCatequese> buscarPorId(Integer id) {
        log.debug("Buscando centro por ID: {}", id);
        return repository.findById(id);
    }
    
    public void remover(Integer id) {
        log.info("Removendo centro ID: {}", id);
        CatequeseCentroCatequese centro = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Centro não encontrado com ID: " + id));
        
        centro.apagar(EstadoDeRegisto.APAGADO);
        repository.save(centro);
    }
    
    public void recuperar(Integer id) {
        log.info("Recuperando centro ID: {}", id);
        CatequeseCentroCatequese centro = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Centro não encontrado com ID: " + id));
        
        centro.recuperar();
        repository.save(centro);
    }
    
    private void validarDuplicatas(CatequeseCentroCatequese centro) {
        var existente = repository.findByNome(centro.getNomeCentro());
        
        if (existente.isPresent()) {
            log.warn("Centro duplicado: {}", centro.getNomeCentro());
            throw new BusinessException("Já existe um centro com este nome");
        }
    }
    
    private void validarDadosObrigatorios(CatequeseCentroCatequese centro) {
        if (centro.getNomeCentro() == null || centro.getNomeCentro().trim().isEmpty()) {
            throw new BusinessException("Nome do centro é obrigatório");
        }
        
        if (centro.getIdParoquia() == null) {
            throw new BusinessException("Paróquia é obrigatória");
        }
    }
}
