package mg.itu.p4239.service;

import java.security.SecureRandom;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.google.zxing.WriterException;
import com.passerelle.database.Database;

import mg.itu.p4239.model.Patient;
import mg.itu.p4239.model.Personne;

public class PatientService {

    private static final String SELECT_BASE =
            "SELECT pa.id_patient, pe.id_personne, pe.nom, pe.prenom, pe.adresse, pe.telephone, pe.mdp "
          + "FROM patients pa JOIN personne pe ON pe.id_personne = pa.id_personne ";

    private static final String ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final int LONGUEUR_MDP = 10;
    private static final SecureRandom RANDOM = new SecureRandom();

    /* ---------------------------------------------------------------- lecture */

    public List<Patient> list() throws SQLException {
        List<Patient> patients = new ArrayList<>();

        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(SELECT_BASE + "ORDER BY pa.id_patient")) {

            while (rs.next()) {
                patients.add(map(rs));
            }
        }
        return patients;
    }

    public Patient get(int idPatient) throws SQLException {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(SELECT_BASE + "WHERE pa.id_patient = ?")) {

            ps.setInt(1, idPatient);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    /** Profil du patient connecte, a partir de l'id de personne stocke en session. */
    public Patient profil(int idPersonne) throws SQLException {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(SELECT_BASE + "WHERE pe.id_personne = ?")) {

            ps.setInt(1, idPersonne);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    /* ---------------------------------------------------------------- ecriture */

    public Patient create(Patient p) throws SQLException {
        String mdp = nouveauMotDePasse();

        String insertPersonne =
                "INSERT INTO personne (nom, prenom, adresse, telephone, mdp, role) "
              + "VALUES (?, ?, ?, ?, ?, ?) RETURNING id_personne";
        String insertPatient = "INSERT INTO patients (id_personne) VALUES (?)";

        try (Connection c = Database.getConnection()) {
            c.setAutoCommit(false);
            try {
                int idPersonne;
                try (PreparedStatement ps = c.prepareStatement(insertPersonne)) {
                    ps.setString(1, p.getNom());
                    ps.setString(2, p.getPrenom());
                    ps.setString(3, p.getAdresse());
                    ps.setString(4, p.getTelephone());
                    ps.setString(5, mdp);
                    ps.setString(6, Personne.ROLE_PATIENT);
                    try (ResultSet rs = ps.executeQuery()) {
                        rs.next();
                        idPersonne = rs.getInt(1);
                    }
                }

                try (PreparedStatement ps = c.prepareStatement(insertPatient)) {
                    ps.setInt(1, idPersonne);
                    ps.executeUpdate();
                }
                
                c.commit();
                p.setIdPersonne(idPersonne);
                p.setMdp(mdp);
            } catch (SQLException e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
        return p;
    }

    public boolean update(Patient p) throws SQLException {
        String sql = "UPDATE personne SET nom = ?, prenom = ?, adresse = ?, telephone = ? "
                   + "WHERE id_personne = (SELECT id_personne FROM patients WHERE id_patient = ?)";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, p.getNom());
            ps.setString(2, p.getPrenom());
            ps.setString(3, p.getAdresse());
            ps.setString(4, p.getTelephone());
            ps.setInt(5, p.getIdPatient());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int idPatient) throws SQLException {
        try (Connection c = Database.getConnection()) {
            c.setAutoCommit(false);
            try {
                Integer idPersonne = null;
                try (PreparedStatement ps = c.prepareStatement(
                        "DELETE FROM patients WHERE id_patient = ? RETURNING id_personne")) {
                    ps.setInt(1, idPatient);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            idPersonne = rs.getInt(1);
                        }
                    }
                }

                if (idPersonne == null) {
                    c.rollback();
                    return false;
                }

                try (PreparedStatement ps = c.prepareStatement(
                        "DELETE FROM personne WHERE id_personne = ?")) {
                    ps.setInt(1, idPersonne);
                    ps.executeUpdate();
                }

                c.commit();
                return true;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }

    /* ---------------------------------------------------------------- metier */

    /** Regle metier de saisie : renvoie le message d'erreur, ou null si la saisie est valide. */
    public String valider(Patient patient) {
        if (patient.getNom() == null || patient.getNom().isBlank()) {
            return "Le nom est obligatoire.";
        }
        if (patient.getTelephone() == null || patient.getTelephone().isBlank()) {
            return "Le telephone est obligatoire.";
        }
        return null;
    }

    /** Lien de connexion du patient, accessible depuis le reseau local. */
    public String lienQr(Patient patient) {
        return UrlService.lienConnexion(patient.getTelephone(), patient.getMdp());
    }

    /** Le QR code (data URI) : il pointe vers l'URL de l'application sur le reseau local. */
    public String qrCode(Patient patient) throws WriterException {
        return QrCodeService.dataUri(lienQr(patient), 300);
    }

    public static String nouveauMotDePasse() {
        StringBuilder sb = new StringBuilder(LONGUEUR_MDP);
        for (int i = 0; i < LONGUEUR_MDP; i++) {
            sb.append(ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length())));
        }
        return sb.toString();
    }

    private Patient map(ResultSet rs) throws SQLException {
        Patient p = new Patient();
        p.setIdPatient(rs.getInt("id_patient"));
        p.setIdPersonne(rs.getInt("id_personne"));
        p.setNom(rs.getString("nom"));
        p.setPrenom(rs.getString("prenom"));
        p.setAdresse(rs.getString("adresse"));
        p.setTelephone(rs.getString("telephone"));
        p.setMdp(rs.getString("mdp"));
        return p;
    }
}
