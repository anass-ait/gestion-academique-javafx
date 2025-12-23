package ma.examen.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import ma.examen.dao.EleveDAO;
import ma.examen.dao.FiliereDAO;
import ma.examen.model.Eleve;
import ma.examen.model.Filiere;

public class EleveController {

    @FXML private TextField matriculeField;
    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private TextField emailField;

    @FXML private ComboBox<Filiere> filiereCombo;

    @FXML private TableView<Eleve> tableEleve;
    @FXML private TableColumn<Eleve, String> matriculeCol;
    @FXML private TableColumn<Eleve, String> nomCol;
    @FXML private TableColumn<Eleve, String> prenomCol;
    @FXML private TableColumn<Eleve, String> emailCol;

    private final ObservableList<Eleve> data = FXCollections.observableArrayList();

    private final EleveDAO eleveDAO = new EleveDAO();
    private final FiliereDAO filiereDAO = new FiliereDAO();

    @FXML
    public void initialize() {
        matriculeCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getMatricule()));
        nomCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getNom()));
        prenomCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getPrenom()));
        emailCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getEmail()));

        tableEleve.setItems(data);

        loadFilieres();
    }

    private void loadFilieres() {
        try {
            filiereCombo.getItems().setAll(filiereDAO.findAll());
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    @FXML
    private void addEleve() {
        try {
            Filiere filiere = filiereCombo.getValue();
            if (filiere == null) {
                showError("Veuillez choisir une filière");
                return;
            }

            Eleve e = new Eleve();
            e.setMatricule(matriculeField.getText());
            e.setNom(nomField.getText());
            e.setPrenom(prenomField.getText());
            e.setEmail(emailField.getText());
            e.setStatut(Eleve.Statut.ACTIF);

            eleveDAO.insert(e, filiere.getId());
            data.add(e);

            matriculeField.clear();
            nomField.clear();
            prenomField.clear();
            emailField.clear();

        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}

