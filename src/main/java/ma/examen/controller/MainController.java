package ma.examen.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainController {

    @FXML
    private void openFiliere() {
        loadView("filiere-view.fxml", "Gestion des Filières");
    }

    @FXML
    private void openEleve() {
        loadView("eleve-view.fxml", "Gestion des Étudiants");
    }

    @FXML
    private void openCours() {
        loadView("cours-view.fxml", "Gestion des Cours");
    }

    private void loadView(String fxml, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/ma/examen/view/" + fxml)
            );
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}