<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

            <fmt:setLocale value="${sessionScope.lang != null ? sessionScope.lang : 'fr'}" />
            <fmt:setBundle basename="messages" />

            <!DOCTYPE html>
            <html>

            <head>
                <title>
                    <fmt:message key="author.list.title" />
                </title>
                <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" />
            </head>

            <body>

                <header>
                    <div class="container">
                        <div id="branding">
                            <h1><span class="highlight">
                                    <fmt:message key="app.title" />
                                </span></h1>
                        </div>
                        <nav>
                            <ul>
                                <li><a href="books">
                                        <fmt:message key="menu.books" />
                                    </a></li>
                                <li><a href="authors">
                                        <fmt:message key="menu.authors" />
                                    </a></li>
                                <li class="lang-switch">
                                    <a href="lang?val=fr">FR</a> | <a href="lang?val=en">EN</a>
                                </li>
                                <li><a href="logout">
                                        <fmt:message key="menu.logout" />
                                    </a> (${sessionScope.user.login})</li>
                            </ul>
                        </nav>
                    </div>
                </header>

                <div class="container">
                    <h2>
                        <fmt:message key="author.list.title" />
                    </h2>

                    <c:if test="${sessionScope.user.role == 'Admin'}">
                        <a href="authors?action=new" class="btn" style="margin-bottom: 20px;">
                            <fmt:message key="author.add" />
                        </a>
                    </c:if>

                    <table>
                        <thead>
                            <tr>
                                <th>MATRICULE</th>
                                <th>
                                    <fmt:message key="author.firstname" />
                                </th>
                                <th>
                                    <fmt:message key="author.lastname" />
                                </th>
                                <th>
                                    <fmt:message key="author.gender" />
                                </th>
                                <c:if test="${sessionScope.user.role == 'Admin'}">
                                    <th>
                                        <fmt:message key="book.actions" />
                                    </th>
                                </c:if>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="author" items="${listAuthor}">
                                <tr>
                                    <td>
                                        <c:out value="${author.matricule}" />
                                    </td>
                                    <td>
                                        <c:out value="${author.firstname}" />
                                    </td>
                                    <td>
                                        <c:out value="${author.lastname}" />
                                    </td>
                                    <td>
                                        <c:out value="${author.gender}" />
                                    </td>
                                    <c:if test="${sessionScope.user.role == 'Admin'}">
                                        <td>
                                            <a href="authors?action=edit&id=<c:out value='${author.matricule}' />"
                                                class="btn">
                                                <fmt:message key="btn.edit" />
                                            </a>
                                            <c:set var="confirmMsg">
                                                <fmt:message key="confirm.delete" />
                                            </c:set>
                                            <a href="authors?action=delete&id=<c:out value='${author.matricule}' />"
                                                class="btn btn-danger" onclick="return confirm('${confirmMsg}')">
                                                <fmt:message key="btn.delete" />
                                            </a>
                                        </td>
                                    </c:if>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </body>

            </html>