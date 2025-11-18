package co.ao.sigp.catequese.infrastructure.security;

import co.ao.sigp.catequese.domain.model.Utilizador;
import co.ao.sigp.catequese.domain.repository.UtilizadorRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.stream.Collectors;

@Slf4j
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UtilizadorRepository utilizadorRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.debug("Tentando carregar usuário: {}", username);

        Utilizador utilizador = utilizadorRepository.findByUsernameWithPerfil(username)
                .orElseThrow(() -> {
                    log.warn("Usuário não encontrado: {}", username);
                    return new UsernameNotFoundException("Usuário não encontrado: " + username);
                });

        if (utilizador.isBloqueado()) {
            log.warn("Tentativa de acesso com usuário bloqueado: {}", username);
            throw new RuntimeException("Usuário bloqueado");
        }

        if (!utilizador.isAtivo()) {
            log.warn("Tentativa de acesso com usuário inativo: {}", username);
            throw new RuntimeException("Usuário inativo");
        }

        log.info("Usuário carregado com sucesso: {}", username);

        return User.builder()
                .username(utilizador.getUsername())
                .password(utilizador.getPassword())
                .authorities(getAuthorities(utilizador))
                .accountLocked(utilizador.isBloqueado())
                .disabled(!utilizador.isAtivo())
                .build();
    }

    private Collection<? extends GrantedAuthority> getAuthorities(Utilizador utilizador) {
        return utilizador.getPerfil().getPermissoes().stream()
                .map(permissao -> new SimpleGrantedAuthority(permissao.getCodigo()))
                .collect(Collectors.toList());
    }
}
