package com.example.ui;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.example.controller.CestaController;
import com.example.controller.FrutaController;
import com.example.model.Cesta;
import com.example.model.Fruta;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class Img3Controller {

    @FXML
    private Label totalFrutasLabel;

    @FXML
    private Label totalCestasLabel;

    @FXML
    private Label statusConexaoLabel;

    @FXML
    private TextArea logArea;

    private final FrutaController frutaController = new FrutaController();
    private final CestaController cestaController = new CestaController();

    @FXML
    public void initialize() {
        atualizarResumo();
    }

    public void refresh() {
        atualizarResumo();
    }

    @FXML
    private void onAtualizarResumo() {
        atualizarResumo();
    }

    @FXML
    private void onTestarConsulta() {
        executarConsultaAsync();
    }

    @FXML
    private void onLimparLog() {
        logArea.clear();
    }

    private void atualizarResumo() {
        Task<ResumoSnapshot> task = new Task<>() {
            @Override
            protected ResumoSnapshot call() {
                List<Fruta> frutas = frutaController.listarTodas();
                List<Cesta> cestas = cestaController.listarTodas();
                return new ResumoSnapshot(frutas.size(), cestas.size());
            }
        };

        task.setOnSucceeded(event -> {
            ResumoSnapshot resumo = task.getValue();
            totalFrutasLabel.setText(String.valueOf(resumo.totalFrutas()));
            totalCestasLabel.setText(String.valueOf(resumo.totalCestas()));
            statusConexaoLabel.setText("Conexao ativa com o banco.");
        });

        task.setOnFailed(event -> {
            totalFrutasLabel.setText("-");
            totalCestasLabel.setText("-");
            statusConexaoLabel.setText("Falha ao conectar.");
            appendLog(timestamp() + " Erro ao atualizar resumo: " + task.getException().getMessage());
        });

        iniciarTask(task);
    }

    private void executarConsultaAsync() {
        Task<String> task = new Task<>() {
            @Override
            protected String call() {
                List<Fruta> frutas = frutaController.listarTodas();
                List<Cesta> cestas = cestaController.listarTodas();
                return timestamp() + " Consulta OK: " + frutas.size() + " frutas, " + cestas.size() + " cestas.";
            }
        };

        task.setOnSucceeded(event -> {
            appendLog(task.getValue());
            statusConexaoLabel.setText("Conexao ativa com o banco.");
        });

        task.setOnFailed(event -> {
            statusConexaoLabel.setText("Falha na consulta.");
            appendLog(timestamp() + " Erro: " + task.getException().getMessage());
        });

        iniciarTask(task);
    }

    private void iniciarTask(Task<?> task) {
        Thread thread = new Thread(task, "img3-controller-task");
        thread.setDaemon(true);
        thread.start();
    }

    private void appendLog(String mensagem) {
        if (logArea.getText() == null || logArea.getText().isBlank()) {
            logArea.setText(mensagem);
            return;
        }
        logArea.appendText("\n" + mensagem);
    }

    private static String timestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    private record ResumoSnapshot(int totalFrutas, int totalCestas) {
    }
}
