package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.exception.BusinessException;
import co.ao.sigp.catequese.domain.exception.EntityNotFoundException;
import co.ao.sigp.catequese.domain.model.CatequeseSacramento;
import co.ao.sigp.catequese.domain.repository.SacramentoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service para gestão de Sacramentos
 */
@Service
@Transactional
@Slf4j
public class SacramentoService {

    @Autowired
    private SacramentoRepository repository;

    /**
     * Salvar sacramento
     */
    public CatequeseSacramento salvar(CatequeseSacramento sacramento) {
        log.info("Salvando sacramento: {}", sacramento.getNome());
        
        // Validar dados obrigatórios
        validarDadosObrigatorios(sacramento);
        
        // Validar duplicidade
        if (sacramento.getId() == null) {
            validarDuplicidade(sacramento.getNome());
        }
        
        return repository.save(sacramento);
    }

    /**
     * Buscar por ID
     */
    @Transactional(readOnly = true)
    public Optional<CatequeseSacramento> buscarPorId(Integer id) {
        log.debug("Buscando sacramento por ID: {}", id);
        return repository.findById(id);
    }

    /**
     * Listar todos ativos com paginação
     */
    @Transactional(readOnly = true)
    public Page<CatequeseSacramento> listarAtivos(Pageable pageable) {
        log.debug("Listando sacramentos ativos");
        return repository.findAllAtivos(pageable);
    }

    /**
     * Buscar por nome
     */
    @Transactional(readOnly = true)
    public Optional<CatequeseSacramento> buscarPorNome(String nome) {
        log.debug("Buscando sacramento por nome: {}", nome);
        return repository.findByNome(nome);
    }

    /**
     * Listar todos ativos
     */
    @Transactional(readOnly = true)
    public List<CatequeseSacramento> listarTodosAtivos() {
        log.debug("Listando todos sacramentos ativos");
        return repository.findAll().stream()
                .filter(s -> s.getRemovido() == 0)
                .toList();
    }

    /**
     * Remover sacramento (soft delete)
     */
    public void remover(Integer id) {
        log.info("Removendo sacramento ID: {}", id);
        
        CatequeseSacramento sacramento = buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException("Sacramento não encontrado"));
        
        sacramento.setRemovido((byte) 1);
        repository.save(sacramento);
    }

    /**
     * Recuperar sacramento removido
     */
    public void recuperar(Integer id) {
        log.info("Recuperando sacramento ID: {}", id);
        
        CatequeseSacramento sacramento = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sacramento não encontrado"));
        
        sacramento.setRemovido((byte) 0);
        repository.save(sacramento);
    }

    /**
     * Validar dados obrigatórios
     */
    private void validarDadosObrigatorios(CatequeseSacramento sacramento) {
        if (sacramento.getNome() == null || sacramento.getNome().trim().isEmpty()) {
            throw new BusinessException("Nome do sacramento é obrigatório");
        }
    }

    /**
     * Validar duplicidade
     */
    private void validarDuplicidade(String nome) {
        Optional<CatequeseSacramento> existe = repository.findByNome(nome);
        if (existe.isPresent()) {
            throw new BusinessException("Já existe um sacramento com este nome");
        }
    }
}
