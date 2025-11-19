package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.exception.BusinessException;
import co.ao.sigp.catequese.domain.exception.EntityNotFoundException;
import co.ao.sigp.catequese.domain.model.CatequeseEtapaCatequese;
import co.ao.sigp.catequese.domain.repository.EtapaCatequeseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service para gestão de Etapas de Catequese
 */
@Service
@Transactional
@Slf4j
public class EtapaCatequeseService {

    @Autowired
    private EtapaCatequeseRepository repository;

    /**
     * Salvar etapa
     */
    public CatequeseEtapaCatequese salvar(CatequeseEtapaCatequese etapa) {
        log.info("Salvando etapa: {}", etapa.getNomeEtapa());
        
        // Validar dados obrigatórios
        validarDadosObrigatorios(etapa);
        
        // Validar duplicidade
        if (etapa.getId() == null) {
            validarDuplicidade(etapa.getNomeEtapa());
        }
        
        return repository.save(etapa);
    }

    /**
     * Buscar por ID
     */
    @Transactional(readOnly = true)
    public Optional<CatequeseEtapaCatequese> buscarPorId(Integer id) {
        log.debug("Buscando etapa por ID: {}", id);
        return repository.findById(id);
    }

    /**
     * Listar todos ativos com paginação
     */
    @Transactional(readOnly = true)
    public Page<CatequeseEtapaCatequese> listarAtivos(Pageable pageable) {
        log.debug("Listando etapas ativas");
        return repository.findAllAtivos(pageable);
    }

    /**
     * Buscar por nome
     */
    @Transactional(readOnly = true)
    public Optional<CatequeseEtapaCatequese> buscarPorNome(String nome) {
        log.debug("Buscando etapa por nome: {}", nome);
        return repository.findByNome(nome);
    }

    /**
     * Listar todas ativas
     */
    @Transactional(readOnly = true)
    public List<CatequeseEtapaCatequese> listarTodasAtivas() {
        log.debug("Listando todas etapas ativas");
        return repository.findAll().stream()
                .filter(e -> e.getRemovido() == 0)
                .toList();
    }

    /**
     * Remover etapa (soft delete)
     */
    public void remover(Integer id) {
        log.info("Removendo etapa ID: {}", id);
        
        CatequeseEtapaCatequese etapa = buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException("Etapa não encontrada"));
        
        etapa.setRemovido((byte) 1);
        repository.save(etapa);
    }

    /**
     * Recuperar etapa removida
     */
    public void recuperar(Integer id) {
        log.info("Recuperando etapa ID: {}", id);
        
        CatequeseEtapaCatequese etapa = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Etapa não encontrada"));
        
        etapa.setRemovido((byte) 0);
        repository.save(etapa);
    }

    /**
     * Validar dados obrigatórios
     */
    private void validarDadosObrigatorios(CatequeseEtapaCatequese etapa) {
        if (etapa.getNomeEtapa() == null || etapa.getNomeEtapa().trim().isEmpty()) {
            throw new BusinessException("Nome da etapa é obrigatório");
        }
    }

    /**
     * Validar duplicidade
     */
    private void validarDuplicidade(String nome) {
        Optional<CatequeseEtapaCatequese> existe = repository.findByNome(nome);
        if (existe.isPresent()) {
            throw new BusinessException("Já existe uma etapa com este nome");
        }
    }
}
