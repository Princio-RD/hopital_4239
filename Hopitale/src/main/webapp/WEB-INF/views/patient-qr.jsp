<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <title>QR code - <c:out value="${patient.nomComplet}"/></title>
    <style>
        body { font-family: system-ui, sans-serif; margin: 2rem; color: #1f2933; }
        h1 { font-size: 1.4rem; }
        .who { font-size: .9rem; color: #486581; }
        .card { max-width: 26rem; border: 1px solid #d9e2ec; border-radius: 8px; padding: 1.4rem;
                margin-top: 1.2rem; text-align: center; }
        .card dl { text-align: left; display: grid; grid-template-columns: 8rem 1fr; gap: .3rem .6rem; margin: 0 0 1rem; }
        .card dt { color: #627d98; font-size: .9rem; }
        .card dd { margin: 0; font-size: .9rem; }
        img { image-rendering: pixelated; border: 1px solid #d9e2ec; border-radius: 4px; }
        .code { font-family: ui-monospace, monospace; letter-spacing: .12em; font-size: 1rem; margin-top: .6rem; }
        .lien { font-size: .78rem; color: #486581; word-break: break-all; margin-top: .3rem; }
        .message { padding: .6rem .8rem; background: #e3f9e5; border-left: 4px solid #2f9e44; }
        .error { padding: .6rem .8rem; background: #ffe3e3; border-left: 4px solid #e03131; }
        .btn { display: inline-block; padding: .45rem .8rem; background: #0b6bcb; color: #fff;
               text-decoration: none; border-radius: 4px; font-size: .9rem; margin-top: 1rem; }
    </style>
</head>
<body>

<div class="who"><c:out value="${utilisateur}"/> &nbsp;|&nbsp;
    <a href="${pageContext.request.contextPath}/logout">Deconnexion</a></div>

<h1>Mot de passe du patient</h1>

<c:if test="${not empty message}">
    <p class="message"><c:out value="${message}"/></p>
</c:if>
<c:if test="${not empty error}">
    <p class="error"><c:out value="${error}"/></p>
</c:if>

<div class="card">
    <dl>
        <dt>Patient</dt><dd><c:out value="${patient.nomComplet}"/></dd>
        <dt>Telephone</dt><dd><c:out value="${patient.telephone}"/></dd>
        <dt>Adresse</dt><dd><c:out value="${patient.adresse}"/></dd>
    </dl>

    <c:if test="${not empty qr}">
        <img src="${qr}" width="240" height="240" alt="QR code du mot de passe"/>
        <p class="code"><c:out value="${patient.mdp}"/></p>
        <%-- <c:if test="${not empty lien}">
            <p class="lien">Le QR ouvre l'application depuis le reseau local :<br/>
                <c:out value="${lien}"/></p>
        </c:if> --%>
    </c:if>
</div>

<a class="btn" href="${pageContext.request.contextPath}/patients">Retour a la liste</a>

</body>
</html>
