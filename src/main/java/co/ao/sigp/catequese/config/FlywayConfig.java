package co.ao.sigp.catequese.config;

import org.flywaydb.core.Flyway;
import org.springframework.boot.autoconfigure.flyway.FlywayMigrationStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

/**
 * Configuração do Flyway
 * Garante que o Flyway execute ANTES do Hibernate
 */
@Configuration
public class FlywayConfig {

    @Bean(initMethod = "migrate")
    public Flyway flyway(DataSource dataSource) {
        System.out.println("=====================================");
        System.out.println("FLYWAY - Configurando...");
        System.out.println("DataSource: " + dataSource);
        System.out.println("=====================================");
        
        Flyway flyway = Flyway.configure()
            .dataSource(dataSource)
            .locations("classpath:db/migration")
            .baselineOnMigrate(true)
            .baselineVersion("0")
            .validateOnMigrate(false)  // Desabilitar validação de checksum
            .outOfOrder(false)
            .cleanDisabled(true)
            .load();
        
        System.out.println("=====================================");
        System.out.println("FLYWAY MIGRATION - Executando...");
        System.out.println("=====================================");
        
        return flyway;
    }

    @Bean
    public FlywayMigrationStrategy flywayMigrationStrategy() {
        return flyway -> {
            System.out.println("=====================================");
            System.out.println("FLYWAY STRATEGY - Iniciando migrate()");
            System.out.println("=====================================");
            
            var info = flyway.info();
            System.out.println("Migrations pendentes: " + info.pending().length);
            System.out.println("Migrations aplicadas: " + info.applied().length);
            
            // Executar migrations
            int migrationsExecuted = flyway.migrate().migrationsExecuted;
            
            System.out.println("=====================================");
            System.out.println("FLYWAY - " + migrationsExecuted + " migration(s) executada(s)!");
            System.out.println("=====================================");
        };
    }
}
