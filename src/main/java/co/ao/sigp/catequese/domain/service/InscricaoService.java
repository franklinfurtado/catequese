package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.model.CatequeseInscricoes;
import co.ao.sigp.catequese.domain.repository.InscricaoRepository;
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
public class InscricaoService {
    
    @Autowired
    private InscricaoRepository repository;
    
    @Autowired
    private TurmaService turmaService;
    
    public CatequeseInscricoes salvar(CatequeseInscricoes inscricao) {
        log.info("Salvando inscrição tipo: {} - ID: {}", 
            inscricao.getTipoInscricao(), 
            inscricao.getIdCatecumeno() != null ? inscricao.getIdCatecumeno().getId() : 
            inscricao.getIdCatequista() != null ? inscricao.getIdCatequista().getId() : "N/A");
        
        if (inscricao.isNovoRegisto()) {
            validarDuplicatas(inscricao);
            inscricao.prepararNovoRegisto();
            inscricao.setDataInscricao(LocalDate.now());
        } else {
            inscricao.prepararEditarRegisto();
        }
        
        validarTipoInscricao(inscricao);
        validarDadosObrigatorios(inscricao);
        validarCapacidadeTurma(inscricao);
        
        return repository.save(inscricao);
    }
    
    public CatequeseInscricoes confirmarMatricula(Integer inscricaoId) {
        log.info("Confirmando matrícula ID: {}", inscricaoId);
        
        CatequeseInscricoes inscricao = buscarPorId(inscricaoId)
            .orElseThrow(() -> new EntityNotFoundException("Inscrição não encontrada com ID: " + inscricaoId));
        
        if (!"NOVA_INSCRICAO".equalsIgnoreCase(inscricao.getTipoInscricao())) {
            throw new BusinessException("Apenas novas inscrições podem ser confirmadas");
        }
        
        inscricao.setTipoInscricao("CONFIRMACAO_MATRICULA");
        inscricao.setDataConfirmacao(LocalDate.now());
        inscricao.prepararEditarRegisto();
        
        return repository.save(inscricao);
    }
    
    @Transactional(readOnly = true)
    public Page<CatequeseInscricoes> listarAtivas(Pageable pageable) {
        log.debug("Listando inscrições ativas - Página: {}", pageable.getPageNumber());
        return repository.findAllAtivas(pageable);
    }
    
    @Transactional(readOnly = true)
    public List<CatequeseInscricoes> listarPorCatecumeno(Integer catecumenoId) {
        log.debug("Listando inscrições do catecumeno ID: {}", catecumenoId);
        return repository.findByCatecumeno(catecumenoId);
    }
    
    @Transactional(readOnly = true)
    public List<CatequeseInscricoes> listarPorCatequista(Integer catequistaId) {
        log.debug("Listando inscrições do catequista ID: {}", catequistaId);
        return repository.findByCatequista(catequistaId);
    }
    
    @Transactional(readOnly = true)
    public List<CatequeseInscricoes> listarPorCentro(Integer centroId) {
        log.debug("Listando inscrições do centro ID: {}", centroId);
        return repository.findByCentro(centroId);
    }
    
    @Transactional(readOnly = true)
    public List<CatequeseInscricoes> listarPorAnoLetivo(Integer anoLetivoId) {
        log.debug("Listando inscrições do ano letivo ID: {}", anoLetivoId);
        return repository.findByAnoLetivo(anoLetivoId);
    }
    
    @Transactional(readOnly = true)
    public Optional<CatequeseInscricoes> buscarPorId(Integer id) {
        log.debug("Buscando inscrição por ID: {}", id);
        return repository.findById(id);
    }
    
    public void remover(Integer id) {
        log.info("Removendo inscrição ID: {}", id);
        CatequeseInscricoes inscricao = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Inscrição não encontrada com ID: " + id));
        
        inscricao.apagar(EstadoDeRegisto.APAGADO);
        repository.save(inscricao);
    }
    
    public void recuperar(Integer id) {
        log.info("Recuperando inscrição ID: {}", id);
        CatequeseInscricoes inscricao = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Inscrição não encontrada com ID: " + id));
        
        inscricao.recuperar();
        repository.save(inscricao);
    }
    
    private void validarDuplicatas(CatequeseInscricoes inscricao) {
        Optional<CatequeseInscricoes> existente = Optional.empty();
        
        if (inscricao.getIdCatecumeno() != null) {
            existente = repository.findByCatecumenoAndAnoLetivo(
                inscricao.getIdCatecumeno().getId(),
                inscricao.getIdAnoLetivo().getId()
            );
        } else if (inscricao.getIdCatequista() != null) {
            existente = repository.findByCatequistaAndAnoLetivo(
                inscricao.getIdCatequista().getId(),
                inscricao.getIdAnoLetivo().getId()
            );
        }
        
        if (existente.isPresent()) {
            log.warn("Inscrição duplicada encontrada");
            throw new BusinessException("Já existe uma inscrição para este ano letivo");
        }
    }
    
    private void validarTipoInscricao(CatequeseInscricoes inscricao) {
        if (inscricao.getTipoInscricao() == null || inscricao.getTipoInscricao().trim().isEmpty()) {
            throw new BusinessException("Tipo de inscrição é obrigatório");
        }
        
        String tipo = inscricao.getTipoInscricao().toUpperCase();
        if (!tipo.equals("NOVA_INSCRICAO") && !tipo.equals("CONFIRMACAO_MATRICULA")) {
            throw new BusinessException("Tipo de inscrição deve ser NOVA_INSCRICAO ou CONFIRMACAO_MATRICULA");
        }
    }
    
    private void validarDadosObrigatorios(CatequeseInscricoes inscricao) {
        // Deve ter ou catecumeno ou catequista
        if (inscricao.getIdCatecumeno() == null && inscricao.getIdCatequista() == null) {
            throw new BusinessException("Inscrição deve ter catecumeno ou catequista");
        }
        
        if (inscricao.getIdCatecumeno() != null && inscricao.getIdCatequista() != null) {
            throw new BusinessException("Inscrição não pode ter catecumeno e catequista ao mesmo tempo");
        }
        
        // Dados obrigatórios
        if (inscricao.getIdCentroCatequese() == null) {
            throw new BusinessException("Centro de catequese é obrigatório");
        }
        
        if (inscricao.getIdHorarioCatequese() == null) {
            throw new BusinessException("Horário é obrigatório");
        }
        
        if (inscricao.getIdAnoLetivo() == null) {
            throw new BusinessException("Ano letivo é obrigatório");
        }
        
        // Para catecumeno, etapa é obrigatória
        if (inscricao.getIdCatecumeno() != null && inscricao.getIdEtapaCatequese() == null) {
            throw new BusinessException("Etapa de catequese é obrigatória para catecumenos");
        }
    }
    
    private void validarCapacidadeTurma(CatequeseInscricoes inscricao) {
        // Se houver turma associada, validar capacidade
        if (inscricao.getIdTurmaCatequese() != null) {
            var turma = turmaService.buscarPorId(inscricao.getIdTurmaCatequese().getId())
                .orElseThrow(() -> new BusinessException("Turma não encontrada"));
            
            if (turma.getCapacidadeMaxima() != null) {
                Long qtdAtual = turmaService.contarCatecumenosPorTurma(turma.getId());
                
                if (qtdAtual >= turma.getCapacidadeMaxima()) {
                    throw new BusinessException("Turma já atingiu capacidade máxima");
                }
            }
        }
    }
}
