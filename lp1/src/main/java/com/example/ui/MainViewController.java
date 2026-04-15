package com.example.ui;

import javafx.fxml.FXML;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class MainViewController {

    @FXML
    private TabPane tabPane;

    @FXML
    private Tab tabFrutas;

    @FXML
    private Tab tabCestas;

    @FXML
    private Tab tabResumo;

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
        Tab selectedTab = tabPane.getSelectionModel().getSelectedItem();
        if (selectedTab == tabFrutas) {
            img1Controller.refresh();
            return;
        }
        if (selectedTab == tabCestas) {
            img2Controller.refresh();
            return;
        }
        if (selectedTab == tabResumo) {
            img3Controller.refresh();
        }
    }
}
