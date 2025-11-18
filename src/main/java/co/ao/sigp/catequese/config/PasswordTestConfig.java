package co.ao.sigp.catequese.config;

// import lombok.extern.slf4j.Slf4j;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.crypto.password.PasswordEncoder;

// @Slf4j
// @Configuration
public class PasswordTestConfig {

    /**
     * Bean para testar o hash de senha na inicialização
     * Remover após confirmar que a senha está funcionando
     */
    // @Bean
    // public CommandLineRunner testPasswordHash(PasswordEncoder passwordEncoder) {
        // return args -> {
        //     String rawPassword = "admin123";
        //     String storedHash = "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy";
            
        //     log.info("=".repeat(60));
        //     log.info("TESTE DE PASSWORD ENCODER");
        //     log.info("=".repeat(60));
        //     log.info("Senha original: {}", rawPassword);
        //     log.info("Hash armazenado: {}", storedHash);
            
        //     boolean matches = passwordEncoder.matches(rawPassword, storedHash);
        //     log.info("Senha corresponde? {}", matches ? "SIM ✓" : "NÃO ✗");
            
        //     if (!matches) {
        //         String newHash = passwordEncoder.encode(rawPassword);
        //         log.warn("Hash não corresponde! Gerando novo hash:");
        //         log.warn("Novo hash: {}", newHash);
        //         log.warn("Execute no MySQL:");
        //         log.warn("UPDATE seguranca_utilizador SET password = '{}' WHERE username = 'root';", newHash);
        //     } else {
        //         log.info("Hash está correto!");
        //     }
            
        //     log.info("=".repeat(60));
        // };
    // }
}
