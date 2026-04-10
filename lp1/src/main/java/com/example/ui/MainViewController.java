package com.example.ui;

import javafx.fxml.FXML;
import javafx.scene.control.TabPane;

public class MainViewController {

    @FXML
    private TabPane tabPane;

    @FXML
    private Img1Controller img1Controller;

    @FXML
    private Img2Controller img2Controller;

    @FXML
    private Img3Controller img3Controller;

    @FXML
    public void initialize() {
        tabPane.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> refreshCurrentTab());
        refreshCurrentTab();
    }

    private void refreshCurrentTab() {
        String tabText = tabPane.getSelectionModel().getSelectedItem() == null
                ? ""
                : tabPane.getSelectionModel().getSelectedItem().getText();

        if ("Frutas".equals(tabText)) {
            img1Controller.refresh();
            return;
        }
        if ("Cestas".equals(tabText)) {
            img2Controller.refresh();
            return;
        }
        if ("Resumo e Conexao".equals(tabText)) {
            img3Controller.refresh();
        }
    }
}
