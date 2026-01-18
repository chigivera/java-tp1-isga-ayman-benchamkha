<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<fmt:setLocale value="${sessionScope.lang != null ? sessionScope.lang : 'fr'}" />
<fmt:setBundle basename="messages" />

<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="login.title"/></title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" />
</head>
<body>
    <div class="login-form">
        <h2><fmt:message key="login.title"/></h2>
        <c:if test="${not empty error}">
            <div style="color:red; margin-bottom:10px;"><fmt:message key="login.error"/></div>
        </c:if>
        <form action="login" method="post">
            <div class="form-group">
                <label><fmt:message key="login.email"/></label>
                <input type="text" name="email" required />
            </div>
            <div class="form-group">
                <label><fmt:message key="login.password"/></label>
                <input type="password" name="password" required />
            </div>
            <button type="submit" class="btn"><fmt:message key="login.submit"/></button>
        </form>
    </div>
</body>
</html>
