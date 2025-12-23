package ma.examen.dao;

import ma.examen.model.Eleve;
import ma.examen.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EleveDAO {

    public void insert(Eleve e, int filiereId) throws SQLException {

        String sql =
                "INSERT INTO `eleve`(`matricule`, `nom`, `prenom`, `email`, `statut`, `filiere_id`) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getMatricule());
            ps.setString(2, e.getNom());
            ps.setString(3, e.getPrenom());
            ps.setString(4, e.getEmail());
            ps.setString(5, e.getStatut().name());
            ps.setInt(6, filiereId);

            ps.executeUpdate();
        }
    }
}

