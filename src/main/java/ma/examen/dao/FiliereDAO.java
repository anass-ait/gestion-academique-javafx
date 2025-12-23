package ma.examen.dao;

import ma.examen.model.Filiere;
import ma.examen.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FiliereDAO {

    public void insert(Filiere f) throws SQLException {
        String sql = "INSERT INTO filiere(code, nom, description) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, f.getCode());
            ps.setString(2, f.getNom());
            ps.setString(3, f.getDescription());
            ps.executeUpdate();
        }
    }

    public List<Filiere> findAll() throws SQLException {
        List<Filiere> list = new ArrayList<>();
        String sql = "SELECT * FROM filiere";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Filiere f = new Filiere();
                f.setId(rs.getInt("id"));
                f.setCode(rs.getString("code"));
                f.setNom(rs.getString("nom"));
                f.setDescription(rs.getString("description"));
                list.add(f);
            }
        }
        return list;
    }
}
