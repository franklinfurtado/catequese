package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.model.SegurancaUtilizador;
import co.ao.sigp.catequese.domain.repository.UtilizadorRepository;
import co.ao.sigp.catequese.domain.exception.BusinessException;
import co.ao.sigp.catequese.domain.exception.EntityNotFoundException;
import co.ao.sigp.catequese.domain.model.enums.EstadoDeRegisto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@Slf4j
public class UtilizadorService {
    
    @Autowired
    private UtilizadorRepository repository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    private static final int MAX_TENTATIVAS_LOGIN = 5;
    
    public SegurancaUtilizador salvar(SegurancaUtilizador utilizador) {
        log.info("Salvando utilizador: {}", utilizador.getUsername());
        
        if (utilizador.isNovoRegisto()) {
            validarDuplicatas(utilizador);
            utilizador.prepararNovoRegisto();
            
            if (utilizador.getPassword() != null && !utilizador.getPassword().isEmpty()) {
                String senhaCriptografada = passwordEncoder.encode(utilizador.getPassword());
                utilizador.setPassword(senhaCriptografada);
            }
        } else {
            utilizador.prepararEditarRegisto();
        }
        
        validarDadosObrigatorios(utilizador);
        
        return repository.save(utilizador);
    }
    
    public void alterarSenha(Integer utilizadorId, String senhaAtual, String novaSenha) {
        log.info("Alterando senha do utilizador ID: {}", utilizadorId);
        
        SegurancaUtilizador utilizador = buscarPorId(utilizadorId)
            .orElseThrow(() -> new EntityNotFoundException("Utilizador não encontrado"));
        
        if (!passwordEncoder.matches(senhaAtual, utilizador.getPassword())) {
            throw new BusinessException("Senha atual incorreta");
        }
        
        String novaSenhaCriptografada = passwordEncoder.encode(novaSenha);
        utilizador.setPassword(novaSenhaCriptografada);
        utilizador.prepararEditarRegisto();
        
        repository.save(utilizador);
    }
    
    public void resetarSenha(Integer utilizadorId, String novaSenha) {
        log.info("Resetando senha do utilizador ID: {}", utilizadorId);
        
        SegurancaUtilizador utilizador = buscarPorId(utilizadorId)
            .orElseThrow(() -> new EntityNotFoundException("Utilizador não encontrado"));
        
        String novaSenhaCriptografada = passwordEncoder.encode(novaSenha);
        utilizador.setPassword(novaSenhaCriptografada);
        utilizador.setTentativasLogin(0);
        utilizador.setStatus("ATIVO");
        utilizador.prepararEditarRegisto();
        
        repository.save(utilizador);
    }
    
    public void registrarTentativaLogin(String username, boolean sucesso) {
        Optional<SegurancaUtilizador> utilizadorOpt = repository.findByUsername(username);
        
        if (utilizadorOpt.isEmpty()) {
            return;
        }
        
        SegurancaUtilizador utilizador = utilizadorOpt.get();
        
        if (sucesso) {
            utilizador.setTentativasLogin(0);
            utilizador.setDataUltimoAcesso(LocalDateTime.now());
            log.info("Login bem-sucedido para utilizador: {}", username);
        } else {
            int tentativas = utilizador.getTentativasLogin() != null ? utilizador.getTentativasLogin() : 0;
            utilizador.setTentativasLogin(tentativas + 1);
            
            if (utilizador.getTentativasLogin() >= MAX_TENTATIVAS_LOGIN) {
                utilizador.setStatus("BLOQUEADO");
                utilizador.setDataUltimoBloqueio(LocalDateTime.now());
                log.warn("Utilizador bloqueado por excesso de tentativas: {}", username);
            }
            
            log.warn("Tentativa de login falhada para utilizador: {} - Tentativa {}", 
                username, utilizador.getTentativasLogin());
        }
        
        repository.save(utilizador);
    }
    
    public void desbloquear(Integer utilizadorId) {
        log.info("Desbloqueando utilizador ID: {}", utilizadorId);
        
        SegurancaUtilizador utilizador = buscarPorId(utilizadorId)
            .orElseThrow(() -> new EntityNotFoundException("Utilizador não encontrado"));
        
        utilizador.setStatus("ATIVO");
        utilizador.setTentativasLogin(0);
        utilizador.prepararEditarRegisto();
        
        repository.save(utilizador);
    }
    
    @Transactional(readOnly = true)
    public Page<SegurancaUtilizador> listarTodos(Pageable pageable) {
        log.debug("Listando todos os utilizadores - Página: {}", pageable.getPageNumber());
        return repository.findAll(pageable);
    }
    
    @Transactional(readOnly = true)
    public List<SegurancaUtilizador> listarAtivos() {
        log.debug("Listando utilizadores ativos");
        return repository.findByStatus("ATIVO");
    }
    
    @Transactional(readOnly = true)
    public List<SegurancaUtilizador> listarBloqueados() {
        log.debug("Listando utilizadores bloqueados");
        return repository.findByStatus("BLOQUEADO");
    }
    
    @Transactional(readOnly = true)
    public Optional<SegurancaUtilizador> buscarPorId(Integer id) {
        log.debug("Buscando utilizador por ID: {}", id);
        return repository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public Optional<SegurancaUtilizador> buscarPorUsername(String username) {
        log.debug("Buscando utilizador por username: {}", username);
        return repository.findByUsername(username);
    }
    
    @Transactional(readOnly = true)
    public Optional<SegurancaUtilizador> buscarPorEmail(String email) {
        log.debug("Buscando utilizador por email: {}", email);
        return repository.findByEmail(email);
    }
    
    public void remover(Integer id) {
        log.info("Removendo utilizador ID: {}", id);
        SegurancaUtilizador utilizador = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Utilizador não encontrado com ID: " + id));
        
        utilizador.apagar(EstadoDeRegisto.APAGADO);
        repository.save(utilizador);
    }
    
    public void recuperar(Integer id) {
        log.info("Recuperando utilizador ID: {}", id);
        SegurancaUtilizador utilizador = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Utilizador não encontrado com ID: " + id));
        
        utilizador.recuperar();
        repository.save(utilizador);
    }
    
    private void validarDuplicatas(SegurancaUtilizador utilizador) {
        // Validar username
        if (repository.findByUsername(utilizador.getUsername()).isPresent()) {
            log.warn("Username duplicado: {}", utilizador.getUsername());
            throw new BusinessException("Já existe um utilizador com este username");
        }
        
        // Validar email
        if (utilizador.getEmail() != null && !utilizador.getEmail().isEmpty()) {
            if (repository.findByEmail(utilizador.getEmail()).isPresent()) {
                log.warn("Email duplicado: {}", utilizador.getEmail());
                throw new BusinessException("Já existe um utilizador com este email");
            }
        }
    }
    
    private void validarDadosObrigatorios(SegurancaUtilizador utilizador) {
        if (utilizador.getUsername() == null || utilizador.getUsername().trim().isEmpty()) {
            throw new BusinessException("Username é obrigatório");
        }
        
        if (utilizador.getNome() == null || utilizador.getNome().trim().isEmpty()) {
            throw new BusinessException("Nome é obrigatório");
        }
        
        if (utilizador.getPerfil() == null) {
            throw new BusinessException("Perfil é obrigatório");
        }
        
        if (utilizador.isNovoRegisto() && 
            (utilizador.getPassword() == null || utilizador.getPassword().isEmpty())) {
            throw new BusinessException("Senha é obrigatória para novo utilizador");
        }
    }
}
