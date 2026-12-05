package mg.itu.p4239.service;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.URLEncoder;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Service : construit les URLs accessibles depuis le reseau local.
 * Le QR code du patient encode une de ces URLs : scanne depuis un telephone
 * connecte au meme Wi-Fi, il ouvre directement l'application.
 */
public final class UrlService {

    /** Port HTTP de Tomcat. */
    public static final int PORT = 8084;

    /** Nom du contexte (nom du WAR deploye). */
    public static final String CONTEXTE = "Hopitale";

    private UrlService() {
    }

    /** URL de base vue depuis le reseau local, ex. http://192.168.1.20:8084/Hopitale */
    public static String base() {
        return "http://" + adresseLocale() + ":" + PORT + "/" + CONTEXTE;
    }

    /** Lien de connexion automatique encode dans le QR code du patient. */
    public static String lienConnexion(String telephone, String mdp) {
        return base() + "/login/qr?telephone=" + encoder(telephone) + "&mdp=" + encoder(mdp);
    }

    /** Adresse IPv4 de l'interface utilisee par la route reseau par defaut. */
    public static String adresseLocale() {
        try (DatagramSocket socket = new DatagramSocket()) {
            socket.connect(new InetSocketAddress(InetAddress.getByName("8.8.8.8"), 53));
            InetAddress adresse = socket.getLocalAddress();
            if (adresse instanceof Inet4Address && adresse.isSiteLocalAddress()) {
                return adresse.getHostAddress();
            }
        } catch (IOException e) {
            throw new IllegalStateException("Impossible de determiner l'adresse IPv4 du reseau local.", e);
        }
        throw new IllegalStateException("Aucune adresse IPv4 du reseau local n'est disponible.");
    }

    private static String encoder(String valeur) {
        return URLEncoder.encode(valeur == null ? "" : valeur, StandardCharsets.UTF_8);
    }
}
