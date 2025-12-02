package com.uenp.frota;

import com.uenp.frota.service.FrotaService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class App extends Application {
    
    private FrotaService frotaService;
    
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Inicializar serviço
        frotaService = new FrotaService();
        
        // Carregar tela de login
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/login.fxml"));
        Parent root = loader.load();
        
        // Configurar controlador
        com.uenp.frota.controller.LoginController loginController = loader.getController();
        loginController.setFrotaService(frotaService);
        loginController.setStage(primaryStage);
        
        // Configurar janela
        Scene scene = new Scene(root);
        primaryStage.setTitle("Login - Sistema de Frota UENP");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }
    
    @Override
    public void stop() throws Exception {
        // Fechar conexões ao sair
        if (frotaService != null) {
            frotaService.fecharConexoes();
        }
        super.stop();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}