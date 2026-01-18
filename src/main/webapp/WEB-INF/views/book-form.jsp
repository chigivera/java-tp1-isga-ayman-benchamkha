<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

            <fmt:setLocale value="${sessionScope.lang != null ? sessionScope.lang : 'fr'}" />
            <fmt:setBundle basename="messages" />

            <!DOCTYPE html>
            <html>

            <head>
                <title>
                    <fmt:message key="book.form.title" />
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
                        <fmt:message key="book.form.title" />
                    </h2>

                    <c:if test="${book != null}">
                        <form action="books" method="post">
                            <input type="hidden" name="action" value="update" />
                            <input type="hidden" name="id" value="<c:out value='${book.isbn}' />" />
                            <!-- Used for tracking update but field below is displayed -->
                    </c:if>
                    <c:if test="${book == null}">
                        <form action="books" method="post">
                            <input type="hidden" name="action" value="insert" />
                    </c:if>

                    <div class="form-group">
                        <label>
                            <fmt:message key="book.isbn" />
                        </label>
                        <input type="number" name="isbn" value="<c:out value='${book.isbn}' />" required <c:if
                            test="${book != null}">readonly</c:if> />
                    </div>

                    <div class="form-group">
                        <label>
                            <fmt:message key="book.title" />
                        </label>
                        <input type="text" name="title" value="<c:out value='${book.title}' />" required />
                    </div>

                    <div class="form-group">
                        <label>
                            <fmt:message key="book.desc" />
                        </label>
                        <input type="text" name="description" value="<c:out value='${book.description}' />" />
                    </div>

                    <div class="form-group">
                        <label>
                            <fmt:message key="book.editor" />
                        </label>
                        <select name="editor" required>
                            <option value="ENI" <c:if test="${book.editor == 'ENI'}">selected</c:if>>ENI</option>
                            <option value="DUNOD" <c:if test="${book.editor == 'DUNOD'}">selected</c:if>>DUNOD</option>
                            <option value="FIRST" <c:if test="${book.editor == 'FIRST'}">selected</c:if>>FIRST</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>
                            <fmt:message key="book.author" />
                        </label>
                        <select name="authorId" required>
                            <c:forEach items="${listAuthor}" var="author">
                                <option value="${author.matricule}" <c:if test="${book.authorId == author.matricule}">
                                    selected</c:if> >
                                    ${author.firstname} ${author.lastname}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>
                            <fmt:message key="book.date" /> (yyyy-MM-dd)
                        </label>
                        <input type="date" name="releaseDate"
                            value="<fmt:formatDate value='${book.releaseDate}' pattern='yyyy-MM-dd' />" required />
                    </div>

                    <button type="submit" class="btn">
                        <fmt:message key="book.form.save" />
                    </button>
                    <a href="books" class="btn btn-danger">
                        <fmt:message key="book.form.cancel" />
                    </a>
                    </form>
                </div>
            </body>

            </html>