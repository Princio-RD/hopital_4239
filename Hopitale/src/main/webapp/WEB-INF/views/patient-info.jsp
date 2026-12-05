<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <title>Fiche patient</title>
    <style>
        body { font-family: system-ui, sans-serif; margin: 2rem; color: #1f2933; background: #f5f7fa; }
        main { max-width: 38rem; margin: 3rem auto; }
        h1 { font-size: 1.5rem; }
        .card { background: #fff; border: 1px solid #d9e2ec; border-radius: 8px; padding: 1.5rem; }
        dl { display: grid; grid-template-columns: 10rem 1fr; gap: .8rem; margin: 0; }
        dt { color: #627d98; font-weight: 600; }
        dd { margin: 0; }
        .error { padding: .6rem .8rem; background: #ffe3e3; border-left: 4px solid #e03131; }
        .logout { display: inline-block; margin-top: 1rem; color: #0b6bcb; }
    </style>
</head>
<body>
<main>
    <h1>Fiche d'information du patient</h1>

    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>

    <c:if test="${not empty patient}">
        <section class="card">
            <dl>
                <dt>Numero patient</dt><dd><c:out value="${patient.idPatient}"/></dd>
                <dt>Nom complet</dt><dd><c:out value="${patient.nomComplet}"/></dd>
                <dt>Telephone</dt><dd><c:out value="${patient.telephone}"/></dd>
                <dt>Adresse</dt><dd><c:out value="${patient.adresse}"/></dd>
            </dl>
        </section>
    </c:if>
</main>
</body>
</html>
