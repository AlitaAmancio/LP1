package com.example.ui;

import java.util.List;

import com.example.controller.FrutaController;
import com.example.model.Banana;
import com.example.model.Fruta;
import com.example.model.Uva;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Img1Controller {

    @FXML
    private TextField idField;

    @FXML
    private ComboBox<String> tipoFrutaCombo;

    @FXML
    private TextField nomeField;

    @FXML
    private TextField corField;

    @FXML
    private TextField pesoField;

    @FXML
    private TextField tamanhoField;

    @FXML
    private TextField tipoBananaField;

    @FXML
    private TextField variedadeField;

    @FXML
    private CheckBox semSementeCheck;

    @FXML
    private TextField buscarNomeField;

    @FXML
    private VBox bananaBox;

    @FXML
    private VBox uvaBox;

    @FXML
    private HBox bananaMethodsBox;

    @FXML
    private HBox uvaMethodsBox;

    @FXML
    private TableView<Fruta> frutasTable;

    @FXML
    private TableColumn<Fruta, Long> colId;

    @FXML
    private TableColumn<Fruta, String> colNome;

    @FXML
    private TableColumn<Fruta, String> colTipo;

    @FXML
    private TableColumn<Fruta, String> colCor;

    @FXML
    private TableColumn<Fruta, Double> colPeso;

    @FXML
    private TableColumn<Fruta, String> colTamanho;

    @FXML
    private Label statusLabel;

    private final FrutaController frutaController = new FrutaController();
    private Fruta selecionada;

    @FXML
    public void initialize() {
        tipoFrutaCombo.setItems(FXCollections.observableArrayList("BANANA", "UVA"));
        tipoFrutaCombo.getSelectionModel().select("BANANA");

        colId.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue().getId()));
        colNome.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getNome()));
        colTipo.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getClass().getSimpleName()));
        colCor.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getCor()));
        colPeso.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue().getPeso()));
        colTamanho.setCellValueFactory(data -> {
            Fruta fruta = data.getValue();
            if (fruta instanceof Banana banana && banana.getTamanho() != null) {
                return new ReadOnlyStringWrapper(String.valueOf(banana.getTamanho()));
            }
            return new ReadOnlyStringWrapper("-");
        });

        frutasTable.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            selecionada = newValue;
            preencherFormulario(newValue);
        });

        atualizarCamposEspecificos();
        tipoFrutaCombo.valueProperty().addListener((obs, oldValue, newValue) -> atualizarCamposEspecificos());

        recarregarTabela();
    }

    public void refresh() {
        recarregarTabela();
        atualizarCamposEspecificos();
        if (selecionada != null) {
            selecionarNaTabela(selecionada.getId());
        }
    }

    @FXML
    private void onNovo() {
        limparFormulario();
        setStatus("Novo cadastro preparado.");
    }

    @FXML
    private void onSalvar() {
        try {
            String tipo = tipoFrutaCombo.getValue();
            String nome = textoObrigatorio(nomeField, "Nome");
            String cor = textoObrigatorio(corField, "Cor");
            double peso = parseDoubleObrigatorio(pesoField, "Peso");

            if ("BANANA".equals(tipo)) {
                double tamanho = parseDoubleObrigatorio(tamanhoField, "Tamanho");
                String tipoBanana = textoObrigatorio(tipoBananaField, "Tipo de banana");
                frutaController.criarBanana(nome, cor, peso, tamanho, tipoBanana);
            } else {
                String variedade = textoObrigatorio(variedadeField, "Variedade");
                boolean semSemente = semSementeCheck.isSelected();
                frutaController.criarUva(nome, cor, peso, variedade, semSemente);
            }

            recarregarTabela();
            limparFormulario();
            setStatus("Fruta salva com sucesso.");
        } catch (RuntimeException ex) {
            setStatus("Erro ao salvar: " + ex.getMessage());
        }
    }

    @FXML
    private void onAtualizar() {
        if (selecionada == null) {
            setStatus("Selecione uma fruta para atualizar.");
            return;
        }

        try {
            selecionada.setNome(textoObrigatorio(nomeField, "Nome"));
            selecionada.setCor(textoObrigatorio(corField, "Cor"));
            selecionada.setPeso(parseDoubleObrigatorio(pesoField, "Peso"));

            if (selecionada instanceof Banana banana) {
                banana.setTamanho(parseDoubleObrigatorio(tamanhoField, "Tamanho"));
                banana.setTipo(textoObrigatorio(tipoBananaField, "Tipo de banana"));
            }

            if (selecionada instanceof Uva uva) {
                uva.setVariedade(textoObrigatorio(variedadeField, "Variedade"));
                uva.setSemSemente(semSementeCheck.isSelected());
            }

            frutaController.atualizar(selecionada);
            recarregarTabela();
            setStatus("Fruta atualizada com sucesso.");
        } catch (RuntimeException ex) {
            setStatus("Erro ao atualizar: " + ex.getMessage());
        }
    }

    @FXML
    private void onExcluir() {
        if (selecionada == null || selecionada.getId() == null) {
            setStatus("Selecione uma fruta para excluir.");
            return;
        }

        try {
            frutaController.remover(selecionada.getId());
            recarregarTabela();
            limparFormulario();
            setStatus("Fruta removida com sucesso.");
        } catch (RuntimeException ex) {
            setStatus("Erro ao excluir: " + ex.getMessage());
        }
    }

    @FXML
    private void onLimpar() {
        limparFormulario();
        setStatus("Formulario limpo.");
    }

    @FXML
    private void onRecarregar() {
        recarregarTabela();
        setStatus("Tabela atualizada do banco.");
    }

    @FXML
    private void onBuscarPorNome() {
        String termo = buscarNomeField.getText() == null ? "" : buscarNomeField.getText().trim();
        List<Fruta> frutas = termo.isBlank() ? frutaController.listarTodas() : frutaController.buscarPorNome(termo);
        frutasTable.setItems(FXCollections.observableArrayList(frutas));
        setStatus("Busca concluida. " + frutas.size() + " registro(s).");
    }

    @FXML
    private void onMaturar() {
        Fruta fruta = frutaSelecionadaObrigatoria();
        if (fruta == null) {
            return;
        }
        setStatus(fruta.maturar());
    }

    @FXML
    private void onComer() {
        Fruta fruta = frutaSelecionadaObrigatoria();
        if (fruta == null) {
            return;
        }
        setStatus(fruta.comer());
    }

    @FXML
    private void onDescascar() {
        Fruta fruta = frutaSelecionadaObrigatoria();
        if (fruta == null) {
            return;
        }
        if (!(fruta instanceof Banana banana)) {
            setStatus("Metodo descascar disponivel apenas para Banana.");
            return;
        }
        setStatus(banana.descascar());
    }

    @FXML
    private void onFazerVitamina() {
        Fruta fruta = frutaSelecionadaObrigatoria();
        if (fruta == null) {
            return;
        }
        if (!(fruta instanceof Banana banana)) {
            setStatus("Metodo fazerVitamina disponivel apenas para Banana.");
            return;
        }
        setStatus(banana.fazerVitamina());
    }

    @FXML
    private void onFazerSuco() {
        Fruta fruta = frutaSelecionadaObrigatoria();
        if (fruta == null) {
            return;
        }
        if (!(fruta instanceof Uva uva)) {
            setStatus("Metodo fazerSuco disponivel apenas para Uva.");
            return;
        }
        setStatus(uva.fazerSuco());
    }

    private void recarregarTabela() {
        frutasTable.setItems(FXCollections.observableArrayList(frutaController.listarTodas()));
    }

    private void selecionarNaTabela(Long id) {
        if (id == null) {
            return;
        }

        for (Fruta fruta : frutasTable.getItems()) {
            if (id.equals(fruta.getId())) {
                frutasTable.getSelectionModel().select(fruta);
                preencherFormulario(fruta);
                return;
            }
        }
    }

    private void preencherFormulario(Fruta fruta) {
        if (fruta == null) {
            return;
        }

        idField.setText(fruta.getId() == null ? "" : String.valueOf(fruta.getId()));
        nomeField.setText(fruta.getNome());
        corField.setText(fruta.getCor());
        pesoField.setText(String.valueOf(fruta.getPeso()));

        if (fruta instanceof Banana banana) {
            tipoFrutaCombo.getSelectionModel().select("BANANA");
            tamanhoField.setText(String.valueOf(banana.getTamanho()));
            tipoBananaField.setText(banana.getTipo());
            variedadeField.clear();
            semSementeCheck.setSelected(false);
        } else if (fruta instanceof Uva uva) {
            tipoFrutaCombo.getSelectionModel().select("UVA");
            variedadeField.setText(uva.getVariedade());
            semSementeCheck.setSelected(Boolean.TRUE.equals(uva.getSemSemente()));
            tamanhoField.clear();
            tipoBananaField.clear();
        }

        tipoFrutaCombo.setDisable(true);
        atualizarCamposEspecificos();
    }

    private void limparFormulario() {
        selecionada = null;
        idField.clear();
        nomeField.clear();
        corField.clear();
        pesoField.clear();
        tamanhoField.clear();
        tipoBananaField.clear();
        variedadeField.clear();
        buscarNomeField.clear();
        semSementeCheck.setSelected(false);
        tipoFrutaCombo.setDisable(false);
        tipoFrutaCombo.getSelectionModel().select("BANANA");
        frutasTable.getSelectionModel().clearSelection();
        atualizarCamposEspecificos();
    }

    private void atualizarCamposEspecificos() {
        boolean banana = "BANANA".equals(tipoFrutaCombo.getValue());

        bananaBox.setVisible(banana);
        bananaBox.setManaged(banana);
        uvaBox.setVisible(!banana);
        uvaBox.setManaged(!banana);

        tamanhoField.setDisable(!banana);
        tipoBananaField.setDisable(!banana);

        variedadeField.setDisable(banana);
        semSementeCheck.setDisable(banana);

        bananaMethodsBox.setVisible(banana);
        bananaMethodsBox.setManaged(banana);
        uvaMethodsBox.setVisible(!banana);
        uvaMethodsBox.setManaged(!banana);
    }

    private Fruta frutaSelecionadaObrigatoria() {
        if (selecionada == null) {
            setStatus("Selecione uma fruta na tabela para usar os metodos.");
            return null;
        }
        return selecionada;
    }

    private void setStatus(String mensagem) {
        statusLabel.setText(mensagem);
    }

    private static String textoObrigatorio(TextField field, String label) {
        String value = field.getText();
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " e obrigatorio.");
        }
        return value.trim();
    }

    private static double parseDoubleObrigatorio(TextField field, String label) {
        try {
            return Double.parseDouble(textoObrigatorio(field, label).replace(',', '.'));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(label + " deve ser numerico.");
        }
    }
}
