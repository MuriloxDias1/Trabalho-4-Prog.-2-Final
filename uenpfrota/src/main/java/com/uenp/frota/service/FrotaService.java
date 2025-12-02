package com.uenp.frota.service;

import com.uenp.frota.dao.*;
import com.uenp.frota.model.*;

import java.time.LocalDate;
import java.util.List;

public class FrotaService implements Autenticavel {
    private final VeiculoDao veiculoDao;
    private final MotoristaDao motoristaDao;
    private final OperadorDao operadorDao;
    private final EmprestimoDao emprestimoDao;
    
    private Operador operadorLogado;

    public FrotaService() {
        this.veiculoDao = new VeiculoDao();
        this.motoristaDao = new MotoristaDao();
        this.operadorDao = new OperadorDao();
        this.emprestimoDao = new EmprestimoDao();
        
        // Criar operador admin padrão se não existir
        criarOperadorPadrao();
    }

    private void criarOperadorPadrao() {
        if (operadorDao.buscarPorLogin("admin") == null) {
            Operador admin = new Operador("001", "Administrador", "admin", "admin123");
            operadorDao.inserir(admin);
        }
    }

    // Métodos de autenticação
    @Override
    public boolean autenticar(String login, String senha) {
        Operador operador = operadorDao.autenticar(login, senha);
        if (operador != null) {
            this.operadorLogado = operador;
            return true;
        }
        return false;
    }
    
    public void logout() {
        this.operadorLogado = null;
    }
    
    public Operador getOperadorLogado() {
        return operadorLogado;
    }
    
    public boolean isAutenticado() {
        return operadorLogado != null;
    }

    // Métodos para Veículos
    public void cadastrarVeiculo(Veiculo veiculo) throws IllegalArgumentException {
        if (veiculoDao.placaExiste(veiculo.getPlaca())) {
            throw new IllegalArgumentException("Veículo com esta placa já cadastrado");
        }
        veiculoDao.inserir(veiculo);
    }
    
    public List<Veiculo> listarVeiculos() {
        return veiculoDao.listarAtivos();
    }
    
    public List<Veiculo> listarVeiculosDisponiveis() {
        return veiculoDao.buscarDisponiveis();
    }
    
    public Veiculo buscarVeiculoPorPlaca(String placa) {
        return veiculoDao.buscarPorPlaca(placa);
    }
    
    public void atualizarVeiculo(Veiculo veiculo) {
        veiculoDao.atualizar("placa", veiculo.getPlaca(), veiculo);
    }
    
    public void desativarVeiculo(String placa) {
        Veiculo veiculo = veiculoDao.buscarPorPlaca(placa);
        if (veiculo != null) {
            veiculo.setAtivo(false);
            veiculoDao.atualizar("placa", placa, veiculo);
        }
    }

    // Métodos para Motoristas
    public void cadastrarMotorista(Motorista motorista) throws IllegalArgumentException {
        if (motoristaDao.cnhExiste(motorista.getCnh())) {
            throw new IllegalArgumentException("Motorista com esta CNH já cadastrado");
        }
        motoristaDao.inserir(motorista);
    }
    
    public List<Motorista> listarMotoristas() {
        return motoristaDao.listarAtivos();
    }
    
    public Motorista buscarMotoristaPorCnh(String cnh) {
        return motoristaDao.buscarPorCnh(cnh);
    }
    
    public void atualizarMotorista(Motorista motorista) {
        motoristaDao.atualizar("cnh", motorista.getCnh(), motorista);
    }
    
    public void desativarMotorista(String cnh) {
        Motorista motorista = motoristaDao.buscarPorCnh(cnh);
        if (motorista != null) {
            motorista.setAtivo(false);
            motoristaDao.atualizar("cnh", cnh, motorista);
        }
    }

    // Métodos para Operadores
    public void cadastrarOperador(Operador operador) throws IllegalArgumentException {
        if (operadorDao.buscarPorLogin(operador.getLogin()) != null) {
            throw new IllegalArgumentException("Login já está em uso");
        }
        operadorDao.inserir(operador);
    }
    
    public List<Operador> listarOperadores() {
        return operadorDao.listarAtivos();
    }

    // Métodos para Empréstimos
    public Emprestimo registrarRetirada(String placa, String cnhMotorista) throws IllegalStateException {
        if (!isAutenticado()) {
            throw new IllegalStateException("Operador não autenticado");
        }
        
        Veiculo veiculo = veiculoDao.buscarPorPlaca(placa);
        Motorista motorista = motoristaDao.buscarPorCnh(cnhMotorista);
        
        if (veiculo == null || !veiculo.isAtivo()) {
            throw new IllegalArgumentException("Veículo não encontrado ou inativo");
        }
        
        if (motorista == null || !motorista.isAtivo()) {
            throw new IllegalArgumentException("Motorista não encontrado ou inativo");
        }
        
        // Verifica se o veículo já está emprestado
        Emprestimo emprestimoAtivo = emprestimoDao.buscarEmprestimoAtivoPorVeiculo(placa);
        if (emprestimoAtivo != null) {
            throw new IllegalStateException("Veículo já está em uso");
        }
        
        Emprestimo emprestimo = new Emprestimo(placa, cnhMotorista, operadorLogado.getCodigo());
        emprestimoDao.inserir(emprestimo);
        return emprestimo;
    }
    
    public void registrarDevolucao(String placa) throws IllegalStateException {
        if (!isAutenticado()) {
            throw new IllegalStateException("Operador não autenticado");
        }
        
        Emprestimo emprestimo = emprestimoDao.buscarEmprestimoAtivoPorVeiculo(placa);
        if (emprestimo == null) {
            throw new IllegalArgumentException("Não há empréstimo ativo para este veículo");
        }
        
        emprestimo.finalizar();
        emprestimoDao.atualizar("_id", emprestimo.getId(), emprestimo);
    }
    
    public List<Emprestimo> listarEmprestimosAtivos() {
        return emprestimoDao.listarEmprestimosAtivos();
    }
    
    public List<Emprestimo> buscarUtilizacoesPorData(LocalDate data) {
        return emprestimoDao.buscarPorData(data);
    }
    
    public List<Emprestimo> buscarHistoricoPorVeiculo(String placa) {
        return emprestimoDao.listarPorVeiculoOrdenado(placa);
    }
    
    public List<Emprestimo> buscarHistoricoPorMotorista(String cnh) {
        return emprestimoDao.buscarPorMotorista(cnh);
    }
    
    public List<Emprestimo> buscarTodosEmprestimos() {
        return emprestimoDao.buscarTodosOrdenadosPorData();
    }
    
    public void fecharConexoes() {
        veiculoDao.close();
        motoristaDao.close();
        operadorDao.close();
        emprestimoDao.close();
    }
}