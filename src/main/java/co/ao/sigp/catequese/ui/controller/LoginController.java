package co.ao.sigp.catequese.ui.controller;

import co.ao.sigp.catequese.infrastructure.javafx.StageManager;
import co.ao.sigp.catequese.infrastructure.security.AuthenticationService;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblError;

    @Autowired
    private AuthenticationService authService;

    @Autowired
    private StageManager stageManager;

    @FXML
    public void initialize() {
        log.info("Controlador de login inicializado");
        hideError();
    }

    @FXML
    public void handleLogin() {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        log.debug("Tentativa de login para usuário: {}", username);

        if (username == null || username.trim().isEmpty()) {
            showError("Por favor, digite o usuário");
            return;
        }

        if (password == null || password.trim().isEmpty()) {
            showError("Por favor, digite a senha");
            return;
        }

        try {
            if (authService.authenticate(username, password)) {
                log.info("Login bem-sucedido para: {}", username);
                hideError();
                stageManager.switchScene("/fxml/main.fxml", "SIGP Catequese - Principal");
            } else {
                log.warn("Login falhou para: {}", username);
                showError("Usuário ou senha inválidos");
                txtPassword.clear();
            }
        } catch (Exception e) {
            log.error("Erro ao fazer login", e);
            showError("Erro: " + e.getMessage());
            txtPassword.clear();
        }
    }

    @FXML
    public void handleExit() {
        log.info("Encerrando aplicação");
        Platform.exit();
    }

    private void showError(String message) {
        lblError.setText(message);
        lblError.setVisible(true);
    }

    private void hideError() {
        lblError.setVisible(false);
    }
}
