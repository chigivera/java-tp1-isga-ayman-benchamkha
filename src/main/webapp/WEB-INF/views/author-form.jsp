<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

            <fmt:setLocale value="${sessionScope.lang != null ? sessionScope.lang : 'fr'}" />
            <fmt:setBundle basename="messages" />

            <!DOCTYPE html>
            <html>

            <head>
                <title>
                    <fmt:message key="author.form.title" />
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
                        <fmt:message key="author.form.title" />
                    </h2>

                    <c:if test="${author != null}">
                        <form action="authors" method="post">
                            <input type="hidden" name="action" value="update" />
                            <input type="hidden" name="id" value="<c:out value='${author.matricule}' />" />
                    </c:if>
                    <c:if test="${author == null}">
                        <form action="authors" method="post">
                            <input type="hidden" name="action" value="insert" />
                    </c:if>

                    <div class="form-group">
                        <label>
                            <fmt:message key="author.firstname" />
                        </label>
                        <input type="text" name="firstname" value="<c:out value='${author.firstname}' />" required />
                    </div>

                    <div class="form-group">
                        <label>
                            <fmt:message key="author.lastname" />
                        </label>
                        <input type="text" name="lastname" value="<c:out value='${author.lastname}' />" required />
                    </div>

                    <div class="form-group">
                        <label>
                            <fmt:message key="author.gender" />
                        </label>
                        <select name="gender" required>
                            <option value="Masculin" <c:if test="${author.gender == 'Masculin'}">selected</c:if>
                                >Masculin</option>
                            <option value="Féminin" <c:if test="${author.gender == 'Féminin'}">selected</c:if>>Féminin
                            </option>
                        </select>
                    </div>

                    <button type="submit" class="btn">
                        <fmt:message key="book.form.save" />
                    </button>
                    <a href="authors" class="btn btn-danger">
                        <fmt:message key="book.form.cancel" />
                    </a>
                    </form>
                </div>
            </body>

            </html>