package co.ao.sigp.catequese.infrastructure.javafx;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URL;

@Slf4j
@Component
public class StageManager {

    private Stage primaryStage;
    private final SpringContext springContext;

    @Autowired
    public StageManager(SpringContext springContext) {
        this.springContext = springContext;
    }

    public void setPrimaryStage(Stage stage) {
        this.primaryStage = stage;
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public void switchScene(String fxmlPath, String title) {
        switchScene(fxmlPath, title, 1024, 768);
    }

    public void switchScene(String fxmlPath, String title, double width, double height) {
        try {
            log.info("Carregando tela: {}", fxmlPath);

            URL fxmlUrl = getClass().getResource(fxmlPath);
            if (fxmlUrl == null) {
                log.error("Arquivo FXML não encontrado: {}", fxmlPath);
                throw new RuntimeException("Arquivo FXML não encontrado: " + fxmlPath);
            }

            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            loader.setControllerFactory(SpringContext::getBean);

            Parent root = loader.load();
            Scene scene = new Scene(root, width, height);

            // Adicionar CSS se existir
            String cssPath = fxmlPath.replace(".fxml", ".css").replace("/fxml/", "/css/");
            URL cssUrl = getClass().getResource(cssPath);
            if (cssUrl != null) {
                scene.getStylesheets().add(cssUrl.toExternalForm());
                log.debug("CSS carregado: {}", cssPath);
            }

            primaryStage.setTitle(title);
            primaryStage.setScene(scene);
            primaryStage.show();

            log.info("Tela carregada com sucesso: {}", fxmlPath);

        } catch (IOException e) {
            log.error("Erro ao carregar tela: {}", fxmlPath, e);
            throw new RuntimeException("Erro ao carregar tela: " + fxmlPath, e);
        }
    }

    public void showScene(String fxmlPath, String title) {
        showScene(fxmlPath, title, 1024, 768);
    }

    public void showScene(String fxmlPath, String title, double width, double height) {
        try {
            Stage newStage = new Stage();

            URL fxmlUrl = getClass().getResource(fxmlPath);
            if (fxmlUrl == null) {
                throw new RuntimeException("Arquivo FXML não encontrado: " + fxmlPath);
            }

            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            loader.setControllerFactory(SpringContext::getBean);

            Parent root = loader.load();
            Scene scene = new Scene(root, width, height);

            newStage.setTitle(title);
            newStage.setScene(scene);
            newStage.show();

        } catch (IOException e) {
            log.error("Erro ao abrir janela: {}", fxmlPath, e);
            throw new RuntimeException("Erro ao abrir janela: " + fxmlPath, e);
        }
    }

    public void closeStage() {
        if (primaryStage != null) {
            primaryStage.close();
        }
    }
}
