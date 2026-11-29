package mg.itu.p4239.controller;

import com.passerelle.annotation.Controller;
import com.passerelle.annotation.Role;
import com.passerelle.annotation.Url;
import com.passerelle.mapping.ModelView;
import com.passerelle.session.Session;

import mg.itu.p4239.model.Patient;
import mg.itu.p4239.model.Personne;
import mg.itu.p4239.service.DbErrors;
import mg.itu.p4239.service.PatientService;

import java.sql.SQLException;

/**
 * Controleur : profil du patient connecte, et rien d'autre.
 * Le patient ne voit que sa propre fiche (idPersonne lu en session, jamais dans l'URL).
 */
@Controller
@Role(Personne.ROLE_PATIENT)
public class ProfilController {

    private final PatientService service = new PatientService();

    @Url("/profil")
    public ModelView profil(Session session) {
        ModelView mv = new ModelView("profil");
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
            mv.addItem("qr", service.qrCode(patient));
        } catch (SQLException e) {
            mv.addItem("error", "Connexion BDD impossible : " + DbErrors.describe(e));
        } catch (Exception e) {
            mv.addItem("error", "QR code impossible a generer : " + e.getMessage());
        }
        return mv;
    }
}
