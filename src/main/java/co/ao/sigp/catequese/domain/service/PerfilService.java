package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.model.SegurancaPerfil;
import co.ao.sigp.catequese.domain.repository.PerfilRepository;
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
public class PerfilService {
    
    @Autowired
    private PerfilRepository repository;
    
    public SegurancaPerfil salvar(SegurancaPerfil perfil) {
        log.info("Salvando perfil: {}", perfil.getNome());
        
        if (perfil.isNovoRegisto()) {
            validarDuplicatas(perfil);
            perfil.prepararNovoRegisto();
        } else {
            perfil.prepararEditarRegisto();
        }
        
        validarDadosObrigatorios(perfil);
        
        return repository.save(perfil);
    }
    
    @Transactional(readOnly = true)
    public Page<SegurancaPerfil> listarAtivos(Pageable pageable) {
        log.debug("Listando perfis ativos - Página: {}", pageable.getPageNumber());
        return repository.findAllAtivos(pageable);
    }
    
    @Transactional(readOnly = true)
    public List<SegurancaPerfil> listarTodosAtivos() {
        log.debug("Listando todos os perfis ativos");
        return repository.findAllAtivosList();
    }
    
    @Transactional(readOnly = true)
    public List<SegurancaPerfil> listarPorTipo(String tipo) {
        log.debug("Listando perfis por tipo: {}", tipo);
        return repository.findByTipo(tipo);
    }
    
    @Transactional(readOnly = true)
    public Optional<SegurancaPerfil> buscarPorId(Integer id) {
        log.debug("Buscando perfil por ID: {}", id);
        return repository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public Optional<SegurancaPerfil> buscarPorNome(String nome) {
        log.debug("Buscando perfil por nome: {}", nome);
        return repository.findByNome(nome);
    }
    
    public void remover(Integer id) {
        log.info("Removendo perfil ID: {}", id);
        SegurancaPerfil perfil = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Perfil não encontrado com ID: " + id));
        
        perfil.apagar(EstadoDeRegisto.APAGADO);
        repository.save(perfil);
    }
    
    public void recuperar(Integer id) {
        log.info("Recuperando perfil ID: {}", id);
        SegurancaPerfil perfil = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Perfil não encontrado com ID: " + id));
        
        perfil.recuperar();
        repository.save(perfil);
    }
    
    private void validarDuplicatas(SegurancaPerfil perfil) {
        var existente = repository.findByNome(perfil.getNome());
        
        if (existente.isPresent()) {
            log.warn("Perfil duplicado: {}", perfil.getNome());
            throw new BusinessException("Já existe um perfil com este nome");
        }
    }
    
    private void validarDadosObrigatorios(SegurancaPerfil perfil) {
        if (perfil.getNome() == null || perfil.getNome().trim().isEmpty()) {
            throw new BusinessException("Nome do perfil é obrigatório");
        }
        
        if (perfil.getTipo() == null || perfil.getTipo().trim().isEmpty()) {
            throw new BusinessException("Tipo do perfil é obrigatório");
        }
    }
}
