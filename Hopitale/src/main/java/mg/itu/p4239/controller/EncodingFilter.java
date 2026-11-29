package mg.itu.p4239.controller;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;

/**
 * Force l'encodage UTF-8 de la requete et de la reponse.
 * Sans ce filtre, Tomcat decode le corps des formulaires en US-ASCII et rejette
 * les valeurs accentuees (HTTP 400 : "Character decoding failed").
 */
public class EncodingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        chain.doFilter(request, response);
    }
}
