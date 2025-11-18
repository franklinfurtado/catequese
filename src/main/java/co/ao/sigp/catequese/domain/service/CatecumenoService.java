package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.exception.BusinessException;
import co.ao.sigp.catequese.domain.exception.DuplicateEntityException;
import co.ao.sigp.catequese.domain.exception.EntityNotFoundException;
import co.ao.sigp.catequese.domain.exception.ValidationException;
import co.ao.sigp.catequese.domain.model.CatequeseCatecumeno;
import co.ao.sigp.catequese.domain.model.enums.EstadoDeInscricao;
import co.ao.sigp.catequese.domain.model.enums.EstadoDeRegisto;
import co.ao.sigp.catequese.domain.repository.CatecumenoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;
import java.util.Random;

/**
 * Serviço de negócio para gestão de Catecumenos
 * 
 * Responsabilidades:
 * - CRUD de catecumenos
 * - Validações de regras de negócio
 * - Geração de código único
 * - Controle de duplicatas
 * 
 * @author SIGP-Catequese
 * @version 1.0
 */
@Service
@Transactional
@Slf4j
public class CatecumenoService {
    
    private static final int IDADE_MINIMA = 6;
    private static final String PREFIXO_CODIGO = "CAT";
    
    @Autowired
    private CatecumenoRepository repository;
    
    /**
     * Salva um catecumeno (criar ou atualizar)
     * 
     * @param catecumeno O catecumeno a ser salvo
     * @return O catecumeno salvo
     * @throws ValidationException Se as validações falharem
     * @throws DuplicateEntityException Se for detectada duplicata
     */
    public CatequeseCatecumeno salvar(CatequeseCatecumeno catecumeno) {
        log.info("Salvando catecumeno: {}", catecumeno.getIdDadosPessoais().getNomeCompleto());
        
        try {
            // Validar regras de negócio
            validarRegrasNegocio(catecumeno);
            
            // Preparar registro
            if (catecumeno.isNovoRegisto()) {
                validarDuplicatas(catecumeno);
                catecumeno.prepararNovoRegisto();
                catecumeno.setCodigoCatecumeno(gerarCodigoUnico());
                
                log.info("Novo catecumeno criado com código: {}", catecumeno.getCodigoCatecumeno());
            } else {
                catecumeno.prepararEditarRegisto();
                log.info("Catecumeno atualizado: {}", catecumeno.getCodigoCatecumeno());
            }
            
            // Salvar
            CatequeseCatecumeno salvo = repository.save(catecumeno);
            log.info("Catecumeno salvo com sucesso - ID: {}", salvo.getId());
            
            return salvo;
            
        } catch (BusinessException e) {
            log.error("Erro de negócio ao salvar catecumeno: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Erro inesperado ao salvar catecumeno", e);
            throw new BusinessException("Erro ao salvar catecumeno: " + e.getMessage(), e);
        }
    }
    
    /**
     * Busca catecumeno por ID
     * 
     * @param id O ID do catecumeno
     * @return Optional com o catecumeno se encontrado
     */
    @Transactional(readOnly = true)
    public Optional<CatequeseCatecumeno> buscarPorId(Integer id) {
        log.debug("Buscando catecumeno por ID: {}", id);
        return repository.findById(id);
    }
    
    /**
     * Busca catecumeno por ID e lança exceção se não encontrado
     * 
     * @param id O ID do catecumeno
     * @return O catecumeno encontrado
     * @throws EntityNotFoundException Se não encontrado
     */
    @Transactional(readOnly = true)
    public CatequeseCatecumeno buscarPorIdOuFalhar(Integer id) {
        return buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Catecumeno", id));
    }
    
    /**
     * Busca catecumeno por código
     * 
     * @param codigo O código do catecumeno
     * @return Optional com o catecumeno se encontrado
     */
    @Transactional(readOnly = true)
    public Optional<CatequeseCatecumeno> buscarPorCodigo(String codigo) {
        log.debug("Buscando catecumeno por código: {}", codigo);
        return repository.findByCodigo(codigo);
    }
    
    /**
     * Lista todos os catecumenos ativos com paginação
     * 
     * @param pageable Configuração de paginação
     * @return Page com os catecumenos
     */
    @Transactional(readOnly = true)
    public Page<CatequeseCatecumeno> listarAtivos(Pageable pageable) {
        log.debug("Listando catecumenos ativos - Página: {}", pageable.getPageNumber());
        return repository.findAllAtivos(pageable);
    }
    
    /**
     * Lista todos os catecumenos ativos sem paginação
     * 
     * @return Lista de catecumenos
     */
    @Transactional(readOnly = true)
    public List<CatequeseCatecumeno> listarTodosAtivos() {
        log.debug("Listando todos os catecumenos ativos");
        return repository.findAllAtivos();
    }
    
    /**
     * Busca catecumenos por nome (busca parcial)
     * 
     * @param nome O nome ou parte dele
     * @return Lista de catecumenos encontrados
     */
    @Transactional(readOnly = true)
    public List<CatequeseCatecumeno> buscarPorNome(String nome) {
        log.debug("Buscando catecumenos por nome: {}", nome);
        
        if (nome == null || nome.trim().isEmpty()) {
            throw new ValidationException("Nome para busca não pode ser vazio");
        }
        
        return repository.findByNomeContaining(nome.trim());
    }
    
    /**
     * Busca catecumenos por estado de inscrição
     * 
     * @param estado O estado de inscrição
     * @return Lista de catecumenos
     */
    @Transactional(readOnly = true)
    public List<CatequeseCatecumeno> buscarPorEstadoInscricao(EstadoDeInscricao estado) {
        log.debug("Buscando catecumenos por estado: {}", estado);
        return repository.findByEstadoInscricao(estado);
    }
    
    /**
     * Busca catecumenos por centro de catequese
     * 
     * @param centroId ID do centro
     * @return Lista de catecumenos
     */
    @Transactional(readOnly = true)
    public List<CatequeseCatecumeno> buscarPorCentro(Integer centroId) {
        log.debug("Buscando catecumenos por centro: {}", centroId);
        return repository.findByCentro(centroId);
    }
    
    /**
     * Busca catecumenos por turma
     * 
     * @param turmaId ID da turma
     * @return Lista de catecumenos
     */
    @Transactional(readOnly = true)
    public List<CatequeseCatecumeno> buscarPorTurma(Integer turmaId) {
        log.debug("Buscando catecumenos por turma: {}", turmaId);
        return repository.findByTurma(turmaId);
    }
    
    /**
     * Remove catecumeno (soft delete)
     * 
     * @param id O ID do catecumeno
     * @throws EntityNotFoundException Se não encontrado
     */
    public void remover(Integer id) {
        log.info("Removendo catecumeno ID: {}", id);
        
        CatequeseCatecumeno catecumeno = buscarPorIdOuFalhar(id);
        catecumeno.apagar(EstadoDeRegisto.APAGADO);
        repository.save(catecumeno);
        
        log.info("Catecumeno removido: {}", catecumeno.getCodigoCatecumeno());
    }
    
    /**
     * Recupera catecumeno removido
     * 
     * @param id O ID do catecumeno
     * @throws EntityNotFoundException Se não encontrado
     */
    public void recuperar(Integer id) {
        log.info("Recuperando catecumeno ID: {}", id);
        
        CatequeseCatecumeno catecumeno = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Catecumeno", id));
        
        catecumeno.recuperar();
        repository.save(catecumeno);
        
        log.info("Catecumeno recuperado: {}", catecumeno.getCodigoCatecumeno());
    }
    
    /**
     * Conta total de catecumenos ativos
     * 
     * @return Total de catecumenos
     */
    @Transactional(readOnly = true)
    public Long contarAtivos() {
        return repository.countAtivos();
    }
    
    /**
     * Conta catecumenos por estado de inscrição
     * 
     * @param estado O estado
     * @return Total de catecumenos
     */
    @Transactional(readOnly = true)
    public Long contarPorEstado(EstadoDeInscricao estado) {
        return repository.countByEstadoInscricao(estado);
    }
    
    /**
     * Valida todas as regras de negócio do catecumeno
     * 
     * @param catecumeno O catecumeno a ser validado
     * @throws ValidationException Se alguma validação falhar
     */
    private void validarRegrasNegocio(CatequeseCatecumeno catecumeno) {
        log.debug("Validando regras de negócio do catecumeno");
        
        // Validar dados pessoais
        if (catecumeno.getIdDadosPessoais() == null) {
            throw new ValidationException("Dados pessoais são obrigatórios");
        }
        
        if (catecumeno.getIdDadosPessoais().getNomeCompleto() == null || 
            catecumeno.getIdDadosPessoais().getNomeCompleto().trim().isEmpty()) {
            throw new ValidationException("Nome completo é obrigatório");
        }
        
        if (catecumeno.getIdDadosPessoais().getDataNascimento() == null) {
            throw new ValidationException("Data de nascimento é obrigatória");
        }
        
        // Validar idade mínima
        validarIdadeMinima(catecumeno);
        
        // Validar contactos
        validarContactos(catecumeno);
        
        // Validar estado de inscrição
        if (catecumeno.getEstadoDeInscricao() == null) {
            catecumeno.setEstadoDeInscricao(EstadoDeInscricao.NOVA_INSCRICAO);
        }
        
        log.debug("Validações concluídas com sucesso");
    }
    
    /**
     * Valida idade mínima do catecumeno
     * 
     * @param catecumeno O catecumeno
     * @throws ValidationException Se idade for inferior à mínima
     */
    private void validarIdadeMinima(CatequeseCatecumeno catecumeno) {
        LocalDate dataNascimento = catecumeno.getIdDadosPessoais().getDataNascimento();
        
        if (dataNascimento.isAfter(LocalDate.now())) {
            throw new ValidationException("Data de nascimento não pode ser futura");
        }
        
        int idade = Period.between(dataNascimento, LocalDate.now()).getYears();
        
        if (idade < IDADE_MINIMA) {
            throw new ValidationException(
                String.format("Catecumeno deve ter no mínimo %d anos. Idade atual: %d anos", 
                    IDADE_MINIMA, idade)
            );
        }
        
        log.debug("Idade validada: {} anos", idade);
    }
    
    /**
     * Valida se catecumeno possui ao menos um contacto
     * 
     * @param catecumeno O catecumeno
     * @throws ValidationException Se não possuir contactos
     */
    private void validarContactos(CatequeseCatecumeno catecumeno) {
        if (catecumeno.getIdDadosPessoais().getContactos() == null || 
            catecumeno.getIdDadosPessoais().getContactos().isEmpty()) {
            throw new ValidationException("Catecumeno deve ter pelo menos um contacto registrado");
        }
        
        log.debug("Contactos validados: {} contacto(s)", 
            catecumeno.getIdDadosPessoais().getContactos().size());
    }
    
    /**
     * Valida duplicatas de catecumenos
     * 
     * @param catecumeno O catecumeno a validar
     * @throws DuplicateEntityException Se encontrar duplicatas
     */
    private void validarDuplicatas(CatequeseCatecumeno catecumeno) {
        List<CatequeseCatecumeno> duplicatas = repository.findPossiveisDuplicatas(
            catecumeno.getIdDadosPessoais().getNomeCompleto(),
            catecumeno.getIdDadosPessoais().getDataNascimento()
        );
        
        if (!duplicatas.isEmpty()) {
            log.warn("Detectada possível duplicata: {}", catecumeno.getIdDadosPessoais().getNomeCompleto());
            throw new DuplicateEntityException(
                String.format("Já existe catecumeno com o nome '%s' e data de nascimento %s", 
                    catecumeno.getIdDadosPessoais().getNomeCompleto(),
                    catecumeno.getIdDadosPessoais().getDataNascimento())
            );
        }
    }
    
    /**
     * Gera código único para o catecumeno
     * Formato: CAT{ANO}{0000}
     * Exemplo: CAT20250001
     * 
     * @return O código gerado
     */
    private String gerarCodigoUnico() {
        String codigo;
        int tentativas = 0;
        int maxTentativas = 100;
        
        do {
            int ano = LocalDate.now().getYear();
            int numero = new Random().nextInt(10000);
            codigo = String.format("%s%d%04d", PREFIXO_CODIGO, ano, numero);
            tentativas++;
            
            if (tentativas >= maxTentativas) {
                throw new BusinessException("Não foi possível gerar código único após " + maxTentativas + " tentativas");
            }
            
        } while (repository.existsByCodigo(codigo));
        
        log.debug("Código gerado: {}", codigo);
        return codigo;
    }
}
