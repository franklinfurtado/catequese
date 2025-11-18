package co.ao.sigp.catequese.infrastructure.security;

import co.ao.sigp.catequese.domain.model.Utilizador;
import co.ao.sigp.catequese.domain.model.enums.StatusUtilizador;
import co.ao.sigp.catequese.domain.repository.UtilizadorRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Slf4j
@Service
public class AuthenticationService {

    @Autowired
    private UtilizadorRepository utilizadorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private static final int MAX_TENTATIVAS = 5;
    private static final int MINUTOS_BLOQUEIO = 30;

    @Transactional
    public boolean authenticate(String username, String password) {
        log.info("Tentativa de autenticação para usuário: {}", username);

        Optional<Utilizador> userOpt = utilizadorRepository.findByUsernameWithPerfil(username);

        if (userOpt.isEmpty()) {
            log.warn("Usuário não encontrado: {}", username);
            return false;
        }

        Utilizador utilizador = userOpt.get();
        // utilizador.setPassword(passwordEncoder.encode(password));
        // utilizadorRepository.save(utilizador);
        // log.warn("New Senha: {}", utilizador.getPassword());

        // Verifica se está bloqueado
        if (utilizador.getStatus() == StatusUtilizador.BLOQUEADO) {
            verificarDesbloqueioAutomatico(utilizador);
            if (utilizador.getStatus() == StatusUtilizador.BLOQUEADO) {
                log.warn("Usuário bloqueado: {}", username);
                throw new RuntimeException("Usuário bloqueado. Tente novamente mais tarde.");
            }
        }

        // Verifica se está inativo
        if (!utilizador.isAtivo()) {
            log.warn("Usuário inativo: {}", username);
            throw new RuntimeException("Usuário inativo. Entre em contato com o administrador.");
        }

        // Valida senha
        if (passwordEncoder.matches(password, utilizador.getPassword())) {
            log.info("Autenticação bem-sucedida para: {}", username);
            loginSucesso(utilizador);
            return true;
        } else {
            log.warn("Senha incorreta para usuário: {}", username);
            log.warn("Senha: {}", passwordEncoder.encode(password));
            loginFalha(utilizador);
            return false;
        }
    }

    private void loginSucesso(Utilizador utilizador) {
        utilizador.setTentativasLogin(0);
        utilizador.setDataUltimoAcesso(LocalDateTime.now());
        utilizador.setStatus(StatusUtilizador.ATIVO);
        utilizadorRepository.save(utilizador);
        log.debug("Login registrado com sucesso para: {}", utilizador.getUsername());
    }

    private void loginFalha(Utilizador utilizador) {
        utilizador.setTentativasLogin(utilizador.getTentativasLogin() + 1);

        if (utilizador.getTentativasLogin() >= MAX_TENTATIVAS) {
            utilizador.setStatus(StatusUtilizador.BLOQUEADO);
            utilizador.setDataUltimoBloqueio(LocalDateTime.now());
            log.warn("Usuário bloqueado por excesso de tentativas: {}", utilizador.getUsername());
        }

        utilizadorRepository.save(utilizador);
        log.debug("Tentativa de login falhou para: {}. Tentativas: {}", 
                  utilizador.getUsername(), utilizador.getTentativasLogin());
    }

    private void verificarDesbloqueioAutomatico(Utilizador utilizador) {
        if (utilizador.getDataUltimoBloqueio() != null) {
            LocalDateTime desbloqueio = utilizador.getDataUltimoBloqueio().plusMinutes(MINUTOS_BLOQUEIO);
            if (LocalDateTime.now().isAfter(desbloqueio)) {
                utilizador.setStatus(StatusUtilizador.ATIVO);
                utilizador.setTentativasLogin(0);
                utilizador.setDataUltimoBloqueio(null);
                utilizadorRepository.save(utilizador);
                log.info("Usuário desbloqueado automaticamente: {}", utilizador.getUsername());
            }
        }
    }

    public Utilizador getUsuarioAutenticado(String username) {
        return utilizadorRepository.findByUsernameWithPerfil(username)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }
}
