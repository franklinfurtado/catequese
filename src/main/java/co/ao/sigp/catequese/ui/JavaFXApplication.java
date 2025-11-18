package co.ao.sigp.catequese.ui;

import co.ao.sigp.catequese.CatequeseApplication;
import co.ao.sigp.catequese.infrastructure.javafx.StageManager;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ConfigurableApplicationContext;

@Slf4j
public class JavaFXApplication extends Application {

    private ConfigurableApplicationContext springContext;

    @Override
    public void init() {
        log.info("Inicializando contexto Spring para JavaFX");
        springContext = CatequeseApplication.getApplicationContext();
    }

    @Override
    public void start(Stage primaryStage) {
        try {
            log.info("Iniciando aplicação JavaFX");

            primaryStage.setTitle("SIGP Catequese");
            primaryStage.setResizable(true);
            primaryStage.centerOnScreen();

            StageManager stageManager = springContext.getBean(StageManager.class);
            stageManager.setPrimaryStage(primaryStage);
            stageManager.switchScene("/fxml/login.fxml", "SIGP Catequese - Login", 800, 600);

            log.info("Aplicação JavaFX iniciada com sucesso");

        } catch (Exception e) {
            log.error("Erro ao iniciar aplicação JavaFX", e);
            Platform.exit();
        }
    }

    @Override
    public void stop() {
        log.info("Encerrando aplicação JavaFX");
        if (springContext != null) {
            springContext.close();
        }
    }
}
