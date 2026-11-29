<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="isEdit" value="${not empty patient.idPatient}"/>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <title>${isEdit ? 'Modifier un patient' : 'Nouveau patient'}</title>
    <style>
        body { font-family: system-ui, sans-serif; margin: 2rem; color: #1f2933; }
        h1 { font-size: 1.4rem; }
        .who { font-size: .9rem; color: #486581; }
        form { max-width: 32rem; }
        label { display: block; margin-top: .8rem; font-weight: 600; font-size: .9rem; }
        input { width: 100%; padding: .45rem; border: 1px solid #bcccdc; border-radius: 4px; box-sizing: border-box; }
        .actions { margin-top: 1.2rem; }
        .btn { padding: .5rem 1rem; background: #0b6bcb; color: #fff; border: 0;
               border-radius: 4px; cursor: pointer; text-decoration: none; }
        .link { margin-left: 1rem; }
        .error { padding: .6rem .8rem; background: #ffe3e3; border-left: 4px solid #e03131; }
        .note { font-size: .85rem; color: #627d98; }
    </style>
</head>
<body>

<h1>${isEdit ? 'Modifier le patient' : 'Nouveau patient'}</h1>
<p class="who"><c:out value="${utilisateur}"/> &nbsp;|&nbsp;
    <a href="${pageContext.request.contextPath}/logout">Deconnexion</a></p>

<c:if test="${not empty error}">
    <p class="error"><c:out value="${error}"/></p>
</c:if>

<form action="${pageContext.request.contextPath}${isEdit ? '/patients/update' : '/patients/save'}"
      method="post">

    <c:if test="${isEdit}">
        <input type="hidden" name="patient.idPatient" value="${patient.idPatient}"/>
    </c:if>

    <label for="nom">Nom *</label>
    <input id="nom" type="text" name="patient.nom" required maxlength="20"
           value="<c:out value='${patient.nom}'/>"/>

    <label for="prenom">Prenom</label>
    <input id="prenom" type="text" name="patient.prenom" maxlength="20"
           value="<c:out value='${patient.prenom}'/>"/>

    <label for="adresse">Adresse</label>
    <input id="adresse" type="text" name="patient.adresse" maxlength="15"
           value="<c:out value='${patient.adresse}'/>"/>

    <label for="telephone">Telephone *</label>
    <input id="telephone" type="text" name="patient.telephone" required maxlength="15"
           value="<c:out value='${patient.telephone}'/>"/>

    <c:if test="${not isEdit}">
        <p class="note">Le mot de passe est genere automatiquement et remis sous forme de QR code.</p>
    </c:if>

    <div class="actions">
        <button class="btn" type="submit">${isEdit ? 'Enregistrer' : 'Ajouter'}</button>
        <a class="link" href="${pageContext.request.contextPath}/patients">Annuler</a>
    </div>
</form>

</body>
</html>
