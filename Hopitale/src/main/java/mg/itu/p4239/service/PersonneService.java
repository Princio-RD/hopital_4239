package mg.itu.p4239.service;

import com.passerelle.database.Database;

import mg.itu.p4239.model.Personne;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Service : logique metier et acces a la base pour la table "personne".
 * Pas de DAO : le SQL est ecrit directement ici.
 */
public class PersonneService {

    private static final String COLONNES =
            "id_personne, nom, prenom, adresse, telephone, mdp, role ";

    /**
     * Verifie un couple telephone / mot de passe.
     * @return la personne (avec son role) ou null si les identifiants sont faux.
     */
    public Personne login(String telephone, String mdp) throws SQLException {
        if (telephone == null || telephone.isBlank() || mdp == null || mdp.isBlank()) {
            return null;
        }

        Personne personne = findByTelephone(telephone.trim());
        if (personne == null || !mdp.equals(personne.getMdp())) {
            return null;
        }
        return personne;
    }

    public Personne findByTelephone(String telephone) throws SQLException {
        String sql = "SELECT " + COLONNES + "FROM personne WHERE telephone = ?";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, telephone);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public Personne findById(int idPersonne) throws SQLException {
        String sql = "SELECT " + COLONNES + "FROM personne WHERE id_personne = ?";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, idPersonne);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    private Personne map(ResultSet rs) throws SQLException {
        Personne p = new Personne();
        p.setIdPersonne(rs.getInt("id_personne"));
        p.setNom(rs.getString("nom"));
        p.setPrenom(rs.getString("prenom"));
        p.setAdresse(rs.getString("adresse"));
        p.setTelephone(rs.getString("telephone"));
        p.setMdp(rs.getString("mdp"));
        p.setRole(rs.getString("role"));
        return p;
    }
}
