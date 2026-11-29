package mg.itu.p4239.model;

/**
 * Modele : un patient = une ligne de "personne" + son identifiant dans "patients".
 * Le mot de passe (mdp) est genere par l'application et remis au patient sous forme de QR code.
 */
public class Patient {

    private Integer idPatient;
    private Integer idPersonne;
    private String nom;
    private String prenom;
    private String adresse;
    private String telephone;
    private String mdp;

    public Patient() {
    }

    public Integer getIdPatient() { return idPatient; }
    public void setIdPatient(Integer idPatient) { this.idPatient = idPatient; }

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

    public String getNomComplet() {
        return (nom == null ? "" : nom) + (prenom == null || prenom.isBlank() ? "" : " " + prenom);
    }
}
