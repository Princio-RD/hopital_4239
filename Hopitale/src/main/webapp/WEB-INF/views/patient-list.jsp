<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <title>Patients</title>
    <style>
        body { font-family: system-ui, sans-serif; margin: 2rem; color: #1f2933; }
        h1 { font-size: 1.4rem; }
        .top { display: flex; justify-content: space-between; align-items: baseline; }
        .who { font-size: .9rem; color: #486581; }
        table { border-collapse: collapse; width: 100%; margin-top: 1rem; }
        th, td { border-bottom: 1px solid #d9e2ec; padding: .5rem .6rem; text-align: left; }
        th { background: #f0f4f8; font-weight: 600; }
        a { color: #0b6bcb; }
        .toolbar { margin: 1rem 0; }
        .btn { display: inline-block; padding: .45rem .8rem; background: #0b6bcb; color: #fff;
               text-decoration: none; border-radius: 4px; font-size: .9rem; }
        .message { padding: .6rem .8rem; background: #e3f9e5; border-left: 4px solid #2f9e44; }
        .error { padding: .6rem .8rem; background: #ffe3e3; border-left: 4px solid #e03131; }
        .empty { color: #627d98; font-style: italic; }
    </style>
</head>
<body>

<div class="top">
    <h1>Liste des patients</h1>
    <p class="who">
        <c:out value="${utilisateur}"/> (ADMIN) &nbsp;|&nbsp;
        <a href="${pageContext.request.contextPath}/logout">Deconnexion</a>
    </p>
</div>

<c:if test="${not empty message}">
    <p class="message"><c:out value="${message}"/></p>
</c:if>
<c:if test="${not empty error}">
    <p class="error"><c:out value="${error}"/></p>
</c:if>

<div class="toolbar">
    <a class="btn" href="${pageContext.request.contextPath}/patients/new">Nouveau patient</a>
</div>

<c:choose>
    <c:when test="${empty patients}">
        <p class="empty">Aucun patient enregistre.</p>
    </c:when>
    <c:otherwise>
        <table>
            <thead>
            <tr>
                <th>#</th>
                <th>Nom</th>
                <th>Prenom</th>
                <th>Adresse</th>
                <th>Telephone</th>
                <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="p" items="${patients}">
                <tr>
                    <td>${p.idPatient}</td>
                    <td><c:out value="${p.nom}"/></td>
                    <td><c:out value="${p.prenom}"/></td>
                    <td><c:out value="${p.adresse}"/></td>
                    <td><c:out value="${p.telephone}"/></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/patients/edit?id=${p.idPatient}">Modifier</a>
                        &nbsp;|&nbsp;
                        <a href="${pageContext.request.contextPath}/patients/qr?id=${p.idPatient}">QR code</a>
                        &nbsp;|&nbsp;
                        <a href="${pageContext.request.contextPath}/patients/delete?id=${p.idPatient}"
                           onclick="return confirm('Supprimer ce patient ?');">Supprimer</a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:otherwise>
</c:choose>

</body>
</html>
