<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <title>Connexion - Hopitale</title>
    <style>
        body { font-family: system-ui, sans-serif; margin: 0; background: #f5f7fa; color: #1f2933; }
        .wrap { max-width: 24rem; margin: 6rem auto; background: #fff; padding: 2rem;
                border-radius: 8px; box-shadow: 0 1px 3px rgba(16,42,67,.2); }
        h1 { font-size: 1.3rem; margin: 0 0 .3rem; }
        p.sub { margin: 0 0 1.4rem; color: #627d98; font-size: .9rem; }
        label { display: block; margin-top: .9rem; font-weight: 600; font-size: .9rem; }
        input { width: 100%; padding: .5rem; border: 1px solid #bcccdc; border-radius: 4px; box-sizing: border-box; }
        button { margin-top: 1.4rem; width: 100%; padding: .6rem; border: 0; border-radius: 4px;
                 background: #0b6bcb; color: #fff; font-size: .95rem; cursor: pointer; }
        .error { padding: .6rem .8rem; background: #ffe3e3; border-left: 4px solid #e03131; margin-bottom: 1rem; }
        .hint { margin-top: 1.2rem; font-size: .8rem; color: #829ab1; }
    </style>
</head>
<body>

<div class="wrap">
    <h1>Hopitale</h1>
    <p class="sub">Connexion personnel soignant / patient</p>

    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="post">
        <label for="telephone">Telephone</label>
        <input id="telephone" type="text" name="telephone" required maxlength="15"
               value="<c:out value='${telephone}'/>" autofocus/>

        <label for="mdp">Mot de passe</label>
        <input id="mdp" type="password" name="mdp" required maxlength="30"/>

        <button type="submit">Se connecter</button>
    </form>

    <p class="hint">Le patient se connecte avec le mot de passe de son QR code.</p>
</div>

</body>
</html>
