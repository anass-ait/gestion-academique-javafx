package ma.examen.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import ma.examen.dao.CoursDAO;
import ma.examen.model.Cours;

public class CoursController {

    @FXML private TextField codeField;
    @FXML private TextField intituleField;

    @FXML private TableView<Cours> tableCours;
    @FXML private TableColumn<Cours, String> codeCol;
    @FXML private TableColumn<Cours, String> intituleCol;

    private final ObservableList<Cours> data = FXCollections.observableArrayList();
    private final CoursDAO coursDAO = new CoursDAO();

    @FXML
    public void initialize() {
        codeCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getCode()));
        intituleCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getIntitule()));

        tableCours.setItems(data);
        loadCours();
    }

    private void loadCours() {
        try {
            data.setAll(coursDAO.findAll());
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    @FXML
    private void addCours() {
        try {
            Cours c = new Cours();
            c.setCode(codeField.getText());
            c.setIntitule(intituleField.getText());

            coursDAO.insert(c);
            data.add(c);

            codeField.clear();
            intituleField.clear();

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}

