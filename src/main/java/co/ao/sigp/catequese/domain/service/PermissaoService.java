package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.model.SegurancaPermissao;
import co.ao.sigp.catequese.domain.repository.PermissaoRepository;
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
public class PermissaoService {
    
    @Autowired
    private PermissaoRepository repository;
    
    public SegurancaPermissao salvar(SegurancaPermissao permissao) {
        log.info("Salvando permissão: {}", permissao.getNome());
        
        if (permissao.isNovoRegisto()) {
            validarDuplicatas(permissao);
            permissao.prepararNovoRegisto();
        } else {
            permissao.prepararEditarRegisto();
        }
        
        validarDadosObrigatorios(permissao);
        
        return repository.save(permissao);
    }
    
    @Transactional(readOnly = true)
    public Page<SegurancaPermissao> listarTodas(Pageable pageable) {
        log.debug("Listando todas as permissões - Página: {}", pageable.getPageNumber());
        return repository.findAll(pageable);
    }
    
    @Transactional(readOnly = true)
    public List<SegurancaPermissao> listarTodasLista() {
        log.debug("Listando todas as permissões");
        return repository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<SegurancaPermissao> listarPorModulo(String modulo) {
        log.debug("Listando permissões por módulo: {}", modulo);
        return repository.findByModulo(modulo);
    }
    
    @Transactional(readOnly = true)
    public List<SegurancaPermissao> listarPorPerfil(Integer perfilId) {
        log.debug("Listando permissões do perfil ID: {}", perfilId);
        return repository.findByPerfil(perfilId);
    }
    
    @Transactional(readOnly = true)
    public Optional<SegurancaPermissao> buscarPorId(Integer id) {
        log.debug("Buscando permissão por ID: {}", id);
        return repository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public Optional<SegurancaPermissao> buscarPorCodigo(String codigo) {
        log.debug("Buscando permissão por código: {}", codigo);
        return repository.findByCodigo(codigo);
    }
    
    public void remover(Integer id) {
        log.info("Removendo permissão ID: {}", id);
        SegurancaPermissao permissao = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Permissão não encontrada com ID: " + id));
        
        permissao.apagar(EstadoDeRegisto.APAGADO);
        repository.save(permissao);
    }
    
    public void recuperar(Integer id) {
        log.info("Recuperando permissão ID: {}", id);
        SegurancaPermissao permissao = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Permissão não encontrada com ID: " + id));
        
        permissao.recuperar();
        repository.save(permissao);
    }
    
    private void validarDuplicatas(SegurancaPermissao permissao) {
        var existente = repository.findByCodigo(permissao.getCodigo());
        
        if (existente.isPresent()) {
            log.warn("Permissão duplicada: {}", permissao.getCodigo());
            throw new BusinessException("Já existe uma permissão com este código");
        }
    }
    
    private void validarDadosObrigatorios(SegurancaPermissao permissao) {
        if (permissao.getCodigo() == null || permissao.getCodigo().trim().isEmpty()) {
            throw new BusinessException("Código da permissão é obrigatório");
        }
        
        if (permissao.getNome() == null || permissao.getNome().trim().isEmpty()) {
            throw new BusinessException("Nome da permissão é obrigatório");
        }
        
        if (permissao.getModulo() == null || permissao.getModulo().trim().isEmpty()) {
            throw new BusinessException("Módulo da permissão é obrigatório");
        }
    }
}
