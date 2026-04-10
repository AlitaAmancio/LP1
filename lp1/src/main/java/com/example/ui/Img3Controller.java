package com.example.ui;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.example.controller.CestaController;
import com.example.controller.FrutaController;
import com.example.model.Cesta;
import com.example.model.Fruta;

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
        try {
            List<Fruta> frutas = frutaController.listarTodas();
            List<Cesta> cestas = cestaController.listarTodas();
            String linha = timestamp() + " Consulta OK: " + frutas.size() + " frutas, " + cestas.size() + " cestas.";
            appendLog(linha);
            statusConexaoLabel.setText("Conexao ativa com o banco.");
        } catch (RuntimeException ex) {
            statusConexaoLabel.setText("Falha na consulta.");
            appendLog(timestamp() + " Erro: " + ex.getMessage());
        }
    }

    @FXML
    private void onLimparLog() {
        logArea.clear();
    }

    private void atualizarResumo() {
        try {
            int totalFrutas = frutaController.listarTodas().size();
            int totalCestas = cestaController.listarTodas().size();
            totalFrutasLabel.setText(String.valueOf(totalFrutas));
            totalCestasLabel.setText(String.valueOf(totalCestas));
            statusConexaoLabel.setText("Conexao ativa com o banco.");
        } catch (RuntimeException ex) {
            totalFrutasLabel.setText("-");
            totalCestasLabel.setText("-");
            statusConexaoLabel.setText("Falha ao conectar.");
            appendLog(timestamp() + " Erro ao atualizar resumo: " + ex.getMessage());
        }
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
}
