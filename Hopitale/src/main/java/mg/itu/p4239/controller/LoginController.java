package mg.itu.p4239.controller;

import java.sql.SQLException;

import com.passerelle.annotation.Controller;
import com.passerelle.annotation.Param;
import com.passerelle.annotation.Public;
import com.passerelle.annotation.Url;
import com.passerelle.mapping.ModelView;
import com.passerelle.session.Session;

import mg.itu.p4239.model.Personne;
import mg.itu.p4239.service.DbErrors;
import mg.itu.p4239.service.PersonneService;


@Controller
public class LoginController {

    private final PersonneService personneService = new PersonneService();

    @Public
    @Url("/login/form")
    public ModelView form() {
        return new ModelView("login");
    }

    @Public
    @Url(value = "/login", method = "POST")
    public ModelView login(@Param("telephone") String telephone,
                           @Param("mdp") String mdp,
                           Session session) {

        try {
            Personne personne = personneService.login(telephone, mdp);

            if (personne == null) {
                ModelView mv = new ModelView("login");
                mv.addItem("telephone", telephone == null ? "" : telephone);
                mv.addItem("error", "Telephone ou mot de passe incorrect.");
                return mv;
            }

            ouvrirSession(personne, session);
            return redirect(personne.isAdmin() ? "/patients" : "/profil");

        } catch (SQLException e) {
            ModelView mv = new ModelView("login");
            mv.addItem("telephone", telephone == null ? "" : telephone);
            mv.addItem("error", "Connexion BDD impossible : " + DbErrors.describe(e));
            return mv;
        }
    }

    @Public
    @Url("/login/qr")
    public ModelView connexionQr(@Param("telephone") String telephone,
                                 @Param("mdp") String mdp,
                                 Session session) {

        try {
            Personne personne = personneService.login(telephone, mdp);

            if (personne == null) {
                ModelView mv = new ModelView("login");
                mv.addItem("telephone", telephone == null ? "" : telephone);
                mv.addItem("error", "QR code invalide ou mot de passe change.");
                return mv;
            }

            ouvrirSession(personne, session);
            return redirect(personne.isAdmin() ? "/patients" : "/fiche-patient");

        } catch (SQLException e) {
            ModelView mv = new ModelView("login");
            mv.addItem("telephone", telephone == null ? "" : telephone);
            mv.addItem("error", "Connexion BDD impossible : " + DbErrors.describe(e));
            return mv;
        }
    }

    private void ouvrirSession(Personne personne, Session session) {
        session.add("role", personne.getRole());
        session.add("idPersonne", personne.getIdPersonne());
        session.add("nom", personne.getNom());
        session.add("prenom", personne.getPrenom() == null ? "" : personne.getPrenom());
    }

    @Public
    @Url("/logout")
    public ModelView logout(Session session) {
        session.clear();
        return redirect("/login/form");
    }

    private ModelView redirect(String cible) {
        ModelView mv = new ModelView("redirect");
        mv.addItem("target", cible);
        return mv;
    }
}
