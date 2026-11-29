package mg.itu.p4239.service;

import java.sql.SQLException;

/**
 * Service : traduit une erreur JDBC en message lisible.
 * Le message brut de PostgreSQL arrive illisible (lc_messages cp1252 decode en UTF-8),
 * on ne s'appuie donc que sur le code SQLState.
 */
public final class DbErrors {

    private DbErrors() {
    }

    public static String describe(SQLException e) {
        String state = e.getSQLState();
        if (state == null) {
            return "erreur inconnue, voir les logs Tomcat.";
        }
        switch (state) {
            case "28P01":
                return "mot de passe refuse pour l'utilisateur de la base. Corrige db.user / db.password "
                        + "dans META-INF/web-fragment.xml du moteur, puis reconstruis le projet (code " + state + ").";
            case "28000":
                return "authentification refusee par PostgreSQL, verifie db.user / db.password (code " + state + ").";
            case "3D000":
                return "la base hopitale n'existe pas encore. Lance : psql -U postgres -f Hopitale/scripts/init.SQL (code " + state + ").";
            case "42P01":
            case "42P07":
                return "les tables personne / patients sont absentes. Lance : psql -U postgres -f Hopitale/scripts/init.SQL (code " + state + ").";
            case "42703":
                return "la colonne role manque dans la table personne. Rejoue Hopitale/scripts/init.SQL (code " + state + ").";
            case "08001":
            case "08006":
            case "08003":
                return "PostgreSQL ne repond pas sur localhost:5432, verifie que le service est demarre (code " + state + ").";
            case "23505":
                return "ce telephone (ou ce mot de passe) est deja utilise par une autre personne (code " + state + ").";
            case "23503":
                return "enregistrement lie introuvable dans personne (code " + state + ").";
            case "22001":
                return "une valeur est trop longue pour sa colonne (nom 20, adresse 15, telephone 15) (code " + state + ").";
            default:
                return "erreur SQL " + state + ", voir les logs Tomcat.";
        }
    }
}
