package mg.itu.p4239.model;

/**
 * Modele : une ligne de la table "personne".
 * Tout le monde (admin comme patient) est une personne ; le role distingue les deux.
 */
public class Personne {

    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_PATIENT = "PATIENT";

    private Integer idPersonne;
    private String nom;
    private String prenom;
    private String adresse;
    private String telephone;
    private String mdp;
    private String role;

    public Personne() {
    }

    public Integer getIdPersonne() { return idPersonne; }
    public void setIdPersonne(Integer idPersonne) { this.idPersonne = idPersonne; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getMdp() { return mdp; }
    public void setMdp(String mdp) { this.mdp = mdp; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public boolean isAdmin() { return ROLE_ADMIN.equals(role); }
    public boolean isPatient() { return ROLE_PATIENT.equals(role); }
}
