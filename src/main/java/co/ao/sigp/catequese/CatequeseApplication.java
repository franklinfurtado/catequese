package co.ao.sigp.catequese;

import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Classe principal do Sistema Integrado de Gestão Paroquial - Catequese
 * Integração Spring Boot + JavaFX
 */
@SpringBootApplication
public class CatequeseApplication {

    private static ConfigurableApplicationContext applicationContext;

    public static void main(String[] args) {
        // Inicializar Spring Boot
        applicationContext = new SpringApplicationBuilder(CatequeseApplication.class)
                .headless(false)
                .run(args);
        
        // Lançar JavaFX
        Application.launch(co.ao.sigp.catequese.ui.JavaFXApplication.class, args);
    }

    public static ConfigurableApplicationContext getApplicationContext() {
        return applicationContext;
    }
}
