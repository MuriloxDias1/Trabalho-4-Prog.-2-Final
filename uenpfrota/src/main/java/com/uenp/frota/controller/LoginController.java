package com.uenp.frota.controller;

import com.uenp.frota.service.FrotaService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    @FXML private TextField txtLogin;
    @FXML private PasswordField txtSenha;
    @FXML private Label lblMensagem;
    
    private FrotaService frotaService;
    private Stage stage;
    
    public void setFrotaService(FrotaService frotaService) {
        this.frotaService = frotaService;
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    @FXML
    private void initialize() {
        // Configurar comportamento do campo de senha
        txtSenha.setOnAction(event -> handleLogin());
    }
    
    @FXML
    private void handleLogin() {
        String login = txtLogin.getText().trim();
        String senha = txtSenha.getText();
        
        if (login.isEmpty() || senha.isEmpty()) {
            lblMensagem.setText("Preencha todos os campos");
            return;
        }
        
        try {
            if (frotaService.autenticar(login, senha)) {
                abrirTelaPrincipal();
            } else {
                lblMensagem.setText("Login ou senha incorretos");
                txtSenha.clear();
            }
        } catch (Exception e) {
            lblMensagem.setText("Erro ao autenticar: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void abrirTelaPrincipal() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/main.fxml"));
            Parent root = loader.load();
            
            MainController controller = loader.getController();
            controller.setFrotaService(frotaService);
            controller.setStage(stage);
            
            Scene scene = new Scene(root, 1000, 700);
            stage.setScene(scene);
            stage.setTitle("Sistema de Gerenciamento de Frota - UENP");
            stage.centerOnScreen();
        } catch (IOException e) {
            lblMensagem.setText("Erro ao carregar tela principal");
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleSair() {
        if (frotaService != null) {
            frotaService.fecharConexoes();
        }
        stage.close();
    }
}