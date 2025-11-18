package co.ao.sigp.catequese.ui.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class MainController {

    @FXML
    public void initialize() {
        log.info("Tela principal inicializada");
    }

    @FXML
    public void handleExit() {
        log.info("Saindo da aplicação");
        Platform.exit();
    }

    @FXML
    public void handleCatecumenos() {
        log.info("Abrindo gestão de catecumenos");
        // TODO: Implementar na FASE 2
    }

    @FXML
    public void handleCatequistas() {
        log.info("Abrindo gestão de catequistas");
        // TODO: Implementar na FASE 3
    }

    @FXML
    public void handleTurmas() {
        log.info("Abrindo gestão de turmas");
        // TODO: Implementar na FASE 4
    }
}
