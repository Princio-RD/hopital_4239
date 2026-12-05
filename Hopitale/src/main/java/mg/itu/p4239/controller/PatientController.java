package mg.itu.p4239.controller;

import java.sql.SQLException;
import java.util.Collections;

import com.passerelle.annotation.Controller;
import com.passerelle.annotation.Param;
import com.passerelle.annotation.Role;
import com.passerelle.annotation.Url;
import com.passerelle.mapping.ModelView;
import com.passerelle.session.Session;

import mg.itu.p4239.model.Patient;
import mg.itu.p4239.model.Personne;
import mg.itu.p4239.service.DbErrors;
import mg.itu.p4239.service.PatientService;

@Controller
@Role(Personne.ROLE_ADMIN)
public class PatientController {

    private final PatientService service = new PatientService();

    @Url("/patients")
    public ModelView list(Session session) {
        return listView(null, session);
    }

    @Url("/patients/new")
    public ModelView form(Session session) {
        ModelView mv = new ModelView("patient-form");
        mv.addItem("utilisateur", session.get("nom"));
        return mv;
    }

    @Url("/patients/edit")
    public ModelView edit(@Param("id") Integer id, Session session) {
        if (id == null) {
            return listView("Aucun patient selectionne.", session);
        }

        try {
            Patient patient = service.get(id);
            if (patient == null) {
                return listView("Patient introuvable.", session);
            }

            ModelView mv = new ModelView("patient-form");
            mv.addItem("patient", patient);
            mv.addItem("utilisateur", session.get("nom"));
            return mv;
        } catch (SQLException e) {
            return listView("Lecture impossible : " + DbErrors.describe(e), session);
        }
    }

    @Url(value = "/patients/save", method = "POST")
    public ModelView save(@Param("patient") Patient patient, Session session) {
        String erreur = service.valider(patient);
        if (erreur != null) {
            return formView(patient, erreur, session);
        }

        try {
            Patient cree = service.create(patient);
            return qrView(cree, "Patient ajoute. Remets ce QR code au patient : c'est son mot de passe.", session);
        } catch (SQLException e) {
            return formView(patient, "Enregistrement impossible : " + DbErrors.describe(e), session);
        } catch (Exception e) {
            return formView(patient, "QR code impossible a generer : " + e.getMessage(), session);
        }
    }

    @Url(value = "/patients/update", method = "POST")
    public ModelView update(@Param("patient") Patient patient, Session session) {
        if (patient.getIdPatient() == null) {
            return listView("Aucun patient selectionne.", session);
        }

        String erreur = service.valider(patient);
        if (erreur != null) {
            return formView(patient, erreur, session);
        }

        try {
            boolean modifie = service.update(patient);
            return listView(modifie ? "Patient modifie." : "Patient introuvable.", session);
        } catch (SQLException e) {
            return formView(patient, "Modification impossible : " + DbErrors.describe(e), session);
        }
    }

    @Url("/patients/delete")
    public ModelView delete(@Param("id") Integer id, Session session) {
        if (id == null) {
            return listView("Aucun patient selectionne.", session);
        }

        try {
            boolean supprime = service.delete(id);
            return listView(supprime ? "Patient supprime." : "Patient introuvable.", session);
        } catch (SQLException e) {
            return listView("Suppression impossible : " + DbErrors.describe(e), session);
        }
    }

    /** Fiche du patient avec son mot de passe en QR code (a imprimer / remettre). */
    @Url("/patients/qr")
    public ModelView qr(@Param("id") Integer id, Session session) {
        if (id == null) {
            return listView("Aucun patient selectionne.", session);
        }

        try {
            Patient patient = service.get(id);
            if (patient == null) {
                return listView("Patient introuvable.", session);
            }
            return qrView(patient, null, session);
        } catch (SQLException e) {
            return listView("Lecture impossible : " + DbErrors.describe(e), session);
        } catch (Exception e) {
            return listView("QR code impossible a generer : " + e.getMessage(), session);
        }
    }

    private ModelView listView(String message, Session session) {
        ModelView mv = new ModelView("patient-list");
        mv.addItem("utilisateur", session.get("nom"));

        try {
            mv.addItem("patients", service.list());
        } catch (SQLException e) {
            mv.addItem("patients", Collections.emptyList());
            mv.addItem("error", "Connexion BDD impossible : " + DbErrors.describe(e));
        }

        if (message != null) {
            mv.addItem("message", message);
        }
        return mv;
    }

    private ModelView formView(Patient patient, String erreur, Session session) {
        ModelView mv = new ModelView("patient-form");
        mv.addItem("patient", patient);
        mv.addItem("utilisateur", session.get("nom"));
        mv.addItem("error", erreur);
        return mv;
    }

    private ModelView qrView(Patient patient, String message, Session session) {
        ModelView mv = new ModelView("patient-qr");
        mv.addItem("utilisateur", session.get("nom"));
        mv.addItem("patient", patient);
        if (message != null) {
            mv.addItem("message", message);
        }

        try {
            mv.addItem("lien", service.lienQr(patient));
            mv.addItem("qr", service.qrCode(patient));
        } catch (Exception e) {
            mv.addItem("error", "QR code impossible a generer : " + e.getMessage());
        }
        return mv;
    }
}
