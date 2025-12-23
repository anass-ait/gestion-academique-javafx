package ma.examen.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import ma.examen.dao.FiliereDAO;
import ma.examen.model.Filiere;

public class FiliereController {

    @FXML
    private TextField codeField;

    @FXML
    private TextField nomField;

    @FXML
    private TextArea descField;

    @FXML
    private TableView<Filiere> tableFiliere;

    @FXML
    private TableColumn<Filiere, String> codeCol;

    @FXML
    private TableColumn<Filiere, String> nomCol;

    @FXML
    private TableColumn<Filiere, String> descCol;

    private final ObservableList<Filiere> data = FXCollections.observableArrayList();
    private final FiliereDAO filiereDAO = new FiliereDAO();

    @FXML
    public void initialize() {
        // Lier colonnes ↔ attributs
        codeCol.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getCode()));
        nomCol.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getNom()));
        descCol.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getDescription()));

        tableFiliere.setItems(data);
        loadFilieres();
    }

    private void loadFilieres() {
        try {
            data.clear();
            data.addAll(filiereDAO.findAll());
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    @FXML
    private void addFiliere() {
        try {
            // 1️⃣ Créer l’objet
            Filiere f = new Filiere(
                    codeField.getText(),
                    nomField.getText(),
                    descField.getText()
            );

            // 2️⃣ Insérer en base
            filiereDAO.insert(f);

            // 3️⃣ Ajouter à la table
            data.add(f);

            // 4️⃣ Nettoyer les champs
            codeField.clear();
            nomField.clear();
            descField.clear();

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.show();
    }
}

