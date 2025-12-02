package com.uenp.frota.controller;

import com.uenp.frota.model.*;
import com.uenp.frota.service.FrotaService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.List;

public class MainController {
    @FXML private TabPane tabPane;
    
    // Tab Veículos
    @FXML private Tab tabVeiculos;
    @FXML private TextField txtPlaca;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TableView<Veiculo> tabelaVeiculos;
    @FXML private TableColumn<Veiculo, String> colPlaca;
    @FXML private TableColumn<Veiculo, String> colMarca;
    @FXML private TableColumn<Veiculo, String> colModelo;
    
    // Tab Motoristas
    @FXML private Tab tabMotoristas;
    @FXML private TextField txtCnh;
    @FXML private TextField txtNomeMotorista;
    @FXML private TextField txtEndereco;
    @FXML private TextField txtSetor;
    @FXML private TableView<Motorista> tabelaMotoristas;
    @FXML private TableColumn<Motorista, String> colCnh;
    @FXML private TableColumn<Motorista, String> colNomeMotorista;
    @FXML private TableColumn<Motorista, String> colSetor;
    
    // Tab Empréstimos
    @FXML private Tab tabEmprestimos;
    @FXML private ComboBox<Veiculo> cbVeiculos;
    @FXML private ComboBox<Motorista> cbMotoristas;
    @FXML private Button btnRegistrarRetirada;
    @FXML private TableView<Emprestimo> tabelaEmprestimosAtivos;
    @FXML private TableColumn<Emprestimo, String> colVeiculoAtivo;
    @FXML private TableColumn<Emprestimo, String> colMotoristaAtivo;
    @FXML private TableColumn<Emprestimo, String> colDataRetirada;
    @FXML private Button btnRegistrarDevolucao;
    
    // Tab Consultas
    @FXML private Tab tabConsultas;
    @FXML private DatePicker dpDataConsulta;
    @FXML private TableView<Emprestimo> tabelaEmprestimosData;
    @FXML private TableColumn<Emprestimo, String> colVeiculoData;
    @FXML private TableColumn<Emprestimo, String> colMotoristaData;
    @FXML private TableColumn<Emprestimo, String> colDataRetiradaData;
    @FXML private TextField txtPlacaConsulta;
    @FXML private TableView<Emprestimo> tabelaHistoricoVeiculo;
    @FXML private TableColumn<Emprestimo, String> colVeiculoHistorico;
    @FXML private TableColumn<Emprestimo, String> colMotoristaHistorico;
    @FXML private TableColumn<Emprestimo, String> colDataRetiradaHistorico;
    @FXML private TableColumn<Emprestimo, String> colDataDevolucaoHistorico;
    
    // Status
    @FXML private Label lblUsuarioLogado;
    @FXML private Label lblStatus;
    
    private FrotaService frotaService;
    private Stage stage;
    
    public void setFrotaService(FrotaService frotaService) {
        this.frotaService = frotaService;
        inicializarDados();
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
        stage.setOnCloseRequest(e -> {
            if (frotaService != null) {
                frotaService.fecharConexoes();
            }
        });
    }
    
    @FXML
    private void initialize() {
        configurarTabelas();
    }
    
    private void configurarTabelas() {
        // Tabela de Veículos
        colPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        
        // Tabela de Motoristas
        colCnh.setCellValueFactory(new PropertyValueFactory<>("cnh"));
        colNomeMotorista.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colSetor.setCellValueFactory(new Property