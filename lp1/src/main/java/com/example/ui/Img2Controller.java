package com.example.ui;

import java.util.List;

import com.example.controller.CestaController;
import com.example.controller.FrutaController;
import com.example.model.Cesta;
import com.example.model.Fruta;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class Img2Controller {

    @FXML
    private TextField idField;

    @FXML
    private TextField capacidadeField;

    @FXML
    private ComboBox<Fruta> frutaCombo;

    @FXML
    private TableView<Cesta> cestaTable;

    @FXML
    private TableColumn<Cesta, Long> colId;

    @FXML
    private TableColumn<Cesta, Integer> colCapacidade;

    @FXML
    private TableColumn<Cesta, Integer> colQuantidade;

    @FXML
    private ListView<String> frutasNaCestaList;

    @FXML
    private Label statusLabel;

    private final CestaController cestaController = new CestaController();
    private final FrutaController frutaController = new FrutaController();
    private Cesta selecionada;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue().getId()));
        colCapacidade.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue().getCapacidade()));
        colQuantidade.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue().getFrutas().size()));

        frutaCombo.setCellFactory(list -> new javafx.scene.control.ListCell<>() {
            @Override
            protected void updateItem(Fruta item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getId() + " - " + item.getNome());
            }
        });
        frutaCombo.setButtonCell(new javafx.scene.control.ListCell<>() {
            @Override
            protected void updateItem(Fruta item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getId() + " - " + item.getNome());
            }
        });

        cestaTable.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            selecionada = newValue;
            preencherFormulario(newValue);
        });

        recarregarTudo();
    }

    public void refresh() {
        recarregarTudo();
        if (selecionada != null) {
            selecionarCestaPorId(selecionada.getId());
        }
    }

    @FXML
    private void onNovo() {
        limparFormulario();
        setStatus("Nova cesta pronta para cadastro.");
    }

    @FXML
    private void onSalvar() {
        try {
            int capacidade = parseIntObrigatorio(capacidadeField, "Capacidade");
            cestaController.criar(capacidade);
            recarregarTudo();
            limparFormulario();
            setStatus("Cesta salva com sucesso.");
        } catch (RuntimeException ex) {
            setStatus("Erro ao salvar cesta: " + ex.getMessage());
        }
    }

    @FXML
    private void onAtualizar() {
        if (selecionada == null) {
            setStatus("Selecione uma cesta para atualizar.");
            return;
        }

        try {
            selecionada.setCapacidade(parseIntObrigatorio(capacidadeField, "Capacidade"));
            cestaController.atualizar(selecionada);
            recarregarTudo();
            setStatus("Cesta atualizada com sucesso.");
        } catch (RuntimeException ex) {
            setStatus("Erro ao atualizar cesta: " + ex.getMessage());
        }
    }

    @FXML
    private void onExcluir() {
        if (selecionada == null || selecionada.getId() == null) {
            setStatus("Selecione uma cesta para excluir.");
            return;
        }

        try {
            cestaController.remover(selecionada.getId());
            recarregarTudo();
            limparFormulario();
            setStatus("Cesta removida com sucesso.");
        } catch (RuntimeException ex) {
            setStatus("Erro ao remover cesta: " + ex.getMessage());
        }
    }

    @FXML
    private void onAdicionarFruta() {
        if (selecionada == null || selecionada.getId() == null) {
            setStatus("Selecione uma cesta primeiro.");
            return;
        }

        Fruta fruta = frutaCombo.getValue();
        if (fruta == null || fruta.getId() == null) {
            setStatus("Selecione uma fruta valida.");
            return;
        }

        try {
            cestaController.adicionarFruta(selecionada.getId(), fruta.getId());
            recarregarTudo();
            selecionarCestaPorId(selecionada.getId());
            setStatus("Fruta adicionada na cesta.");
        } catch (RuntimeException ex) {
            setStatus("Erro ao adicionar fruta: " + ex.getMessage());
        }
    }

    @FXML
    private void onRemoverFruta() {
        if (selecionada == null || selecionada.getId() == null) {
            setStatus("Selecione uma cesta primeiro.");
            return;
        }

        Fruta fruta = frutaCombo.getValue();
        if (fruta == null || fruta.getId() == null) {
            setStatus("Selecione a fruta para remover.");
            return;
        }

        try {
            cestaController.removerFruta(selecionada.getId(), fruta.getId());
            recarregarTudo();
            selecionarCestaPorId(selecionada.getId());
            setStatus("Fruta removida da cesta.");
        } catch (RuntimeException ex) {
            setStatus("Erro ao remover fruta: " + ex.getMessage());
        }
    }

    @FXML
    private void onRecarregar() {
        recarregarTudo();
        setStatus("Dados atualizados do banco.");
    }

    @FXML
    private void onLimpar() {
        limparFormulario();
        setStatus("Formulario limpo.");
    }

    private void setStatus(String mensagem) {
        statusLabel.setText(mensagem);
    }

    private void recarregarTudo() {
        List<Cesta> cestas = cestaController.listarTodas();
        cestaTable.setItems(FXCollections.observableArrayList(cestas));

        List<Fruta> frutas = frutaController.listarTodas();
        frutaCombo.setItems(FXCollections.observableArrayList(frutas));

        atualizarListaFrutasNaCesta(null);
    }

    private void preencherFormulario(Cesta cesta) {
        if (cesta == null) {
            return;
        }
        idField.setText(String.valueOf(cesta.getId()));
        capacidadeField.setText(String.valueOf(cesta.getCapacidade()));
        atualizarListaFrutasNaCesta(cesta);
    }

    private void atualizarListaFrutasNaCesta(Cesta cesta) {
        if (cesta == null) {
            frutasNaCestaList.setItems(FXCollections.emptyObservableList());
            return;
        }

        List<String> linhas = cesta.getFrutas().stream()
                .map(f -> f.getId() + " - " + f.getNome() + " (" + f.getClass().getSimpleName() + ")")
                .toList();
        frutasNaCestaList.setItems(FXCollections.observableArrayList(linhas));
    }

    private void limparFormulario() {
        selecionada = null;
        idField.clear();
        capacidadeField.clear();
        frutaCombo.getSelectionModel().clearSelection();
        cestaTable.getSelectionModel().clearSelection();
        frutasNaCestaList.setItems(FXCollections.emptyObservableList());
    }

    private void selecionarCestaPorId(Long id) {
        if (id == null) {
            return;
        }

        for (Cesta cesta : cestaTable.getItems()) {
            if (id.equals(cesta.getId())) {
                cestaTable.getSelectionModel().select(cesta);
                preencherFormulario(cesta);
                break;
            }
        }
    }

    private static int parseIntObrigatorio(TextField field, String label) {
        String value = field.getText();
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " e obrigatorio.");
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(label + " deve ser inteiro.");
        }
    }
}
