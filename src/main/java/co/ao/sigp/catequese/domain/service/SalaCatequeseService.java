package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.exception.BusinessException;
import co.ao.sigp.catequese.domain.exception.EntityNotFoundException;
import co.ao.sigp.catequese.domain.model.CatequeseSalaCatequese;
import co.ao.sigp.catequese.domain.repository.SalaCatequeseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service para gestão de Salas de Catequese
 */
@Service
@Transactional
@Slf4j
public class SalaCatequeseService {

    @Autowired
    private SalaCatequeseRepository repository;

    /**
     * Salvar sala
     */
    public CatequeseSalaCatequese salvar(CatequeseSalaCatequese sala) {
        log.info("Salvando sala: {}", sala.getNomeSala());
        
        // Validar dados obrigatórios
        validarDadosObrigatorios(sala);
        
        // Validar duplicidade
        if (sala.getId() == null) {
            validarDuplicidade(sala.getNomeSala(), sala.getIdCentroCatequese().getId());
        }
        
        return repository.save(sala);
    }

    /**
     * Buscar por ID
     */
    @Transactional(readOnly = true)
    public Optional<CatequeseSalaCatequese> buscarPorId(Integer id) {
        log.debug("Buscando sala por ID: {}", id);
        return repository.findById(id);
    }

    /**
     * Listar todos ativos com paginação
     */
    @Transactional(readOnly = true)
    public Page<CatequeseSalaCatequese> listarAtivos(Pageable pageable) {
        log.debug("Listando salas ativas");
        return repository.findAllAtivos(pageable);
    }

    /**
     * Buscar por centro
     */
    @Transactional(readOnly = true)
    public List<CatequeseSalaCatequese> buscarPorCentro(Integer centroId) {
        log.debug("Buscando salas do centro: {}", centroId);
        return repository.findByCentro(centroId);
    }

    /**
     * Buscar salas disponíveis (ativas e não em uso)
     */
    @Transactional(readOnly = true)
    public List<CatequeseSalaCatequese> buscarDisponiveis(Integer centroId) {
        log.debug("Buscando salas disponíveis do centro: {}", centroId);
        return repository.findByCentro(centroId).stream()
                .filter(s -> s.getAtiva() == 1 && s.getRemovido() == 0)
                .toList();
    }

    /**
     * Listar todos ativos
     */
    @Transactional(readOnly = true)
    public List<CatequeseSalaCatequese> listarTodasAtivas() {
        log.debug("Listando todas salas ativas");
        return repository.findAll().stream()
                .filter(s -> s.getRemovido() == 0)
                .toList();
    }

    /**
     * Ativar/Desativar sala
     */
    public void alterarStatus(Integer id, boolean ativa) {
        log.info("Alterando status da sala ID: {} para: {}", id, ativa);
        
        CatequeseSalaCatequese sala = buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException("Sala não encontrada"));
        
        sala.setAtiva((byte) (ativa ? 1 : 0));
        repository.save(sala);
    }

    /**
     * Remover sala (soft delete)
     */
    public void remover(Integer id) {
        log.info("Removendo sala ID: {}", id);
        
        CatequeseSalaCatequese sala = buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException("Sala não encontrada"));
        
        sala.setRemovido((byte) 1);
        repository.save(sala);
    }

    /**
     * Recuperar sala removida
     */
    public void recuperar(Integer id) {
        log.info("Recuperando sala ID: {}", id);
        
        CatequeseSalaCatequese sala = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sala não encontrada"));
        
        sala.setRemovido((byte) 0);
        repository.save(sala);
    }

    /**
     * Validar dados obrigatórios
     */
    private void validarDadosObrigatorios(CatequeseSalaCatequese sala) {
        if (sala.getNomeSala() == null || sala.getNomeSala().trim().isEmpty()) {
            throw new BusinessException("Nome da sala é obrigatório");
        }
        if (sala.getIdCentroCatequese() == null) {
            throw new BusinessException("Centro de catequese é obrigatório");
        }
        if (sala.getCapacidade() == null || sala.getCapacidade() <= 0) {
            throw new BusinessException("Capacidade deve ser maior que zero");
        }
    }

    /**
     * Validar duplicidade
     */
    private void validarDuplicidade(String nomeSala, Integer centroId) {
        List<CatequeseSalaCatequese> salas = repository.findByCentro(centroId);
        boolean existe = salas.stream()
                .anyMatch(s -> s.getNomeSala().equalsIgnoreCase(nomeSala) && s.getRemovido() == 0);
        
        if (existe) {
            throw new BusinessException("Já existe uma sala com este nome neste centro");
        }
    }
}
