package mg.itu.p4239.controller;

import java.sql.SQLException;

import com.passerelle.annotation.Controller;
import com.passerelle.annotation.Role;
import com.passerelle.annotation.Url;
import com.passerelle.mapping.ModelView;
import com.passerelle.session.Session;

import mg.itu.p4239.model.Patient;
import mg.itu.p4239.model.Personne;
import mg.itu.p4239.service.DbErrors;
import mg.itu.p4239.service.PatientService;

@Controller
@Role(Personne.ROLE_PATIENT)
public class ProfilController {

    private final PatientService service = new PatientService();

    @Url("/profil")
    public ModelView profil(Session session) {
        return fiche(session, "profil");
    }

    @Url("/fiche-patient")
    public ModelView fichePatient(Session session) {
        return fiche(session, "patient-info");
    }

    private ModelView fiche(Session session, String vue) {
        ModelView mv = new ModelView(vue);
        mv.addItem("utilisateur", session.get("nom"));

        Integer idPersonne = (Integer) session.get("idPersonne");
        if (idPersonne == null) {
            mv.addItem("error", "Session invalide : reconnecte-toi.");
            return mv;
        }

        try {
            Patient patient = service.profil(idPersonne);
            if (patient == null) {
                mv.addItem("error", "Aucune fiche patient pour ce compte.");
                return mv;
            }

            mv.addItem("patient", patient);
        } catch (SQLException e) {
            mv.addItem("error", "Connexion BDD impossible : " + DbErrors.describe(e));
        }
        return mv;
    }
}
