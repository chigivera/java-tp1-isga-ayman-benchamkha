<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

            <fmt:setLocale value="${sessionScope.lang != null ? sessionScope.lang : 'fr'}" />
            <fmt:setBundle basename="messages" />

            <!DOCTYPE html>
            <html>

            <head>
                <title>
                    <fmt:message key="book.list.title" />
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
                        <fmt:message key="book.list.title" />
                    </h2>

                    <div style="margin-bottom: 20px; overflow: hidden;">
                        <c:if test="${sessionScope.user.role == 'Admin'}">
                            <a href="books?action=new" class="btn" style="float:left;">
                                <fmt:message key="book.add" />
                            </a>
                        </c:if>

                        <form action="books" method="post" class="search-box">
                            <label>
                                <fmt:message key="book.type" />
                            </label>
                            <select name="type" style="padding: 5px; width: auto; display: inline-block;">
                                <option value="title">
                                    <fmt:message key="book.type.title" />
                                </option>
                                <option value="author">
                                    <fmt:message key="book.type.author" />
                                </option>
                                <option value="date">
                                    <fmt:message key="book.type.date" />
                                </option>
                            </select>
                            <input type="text" name="query" placeholder="<fmt:message key='book.search'/>"
                                style="padding: 5px;">
                            <button type="submit" class="btn">GO</button>
                        </form>
                    </div>

                    <table>
                        <thead>
                            <tr>
                                <th>
                                    <fmt:message key="book.isbn" />
                                </th>
                                <th>
                                    <fmt:message key="book.title" />
                                </th>
                                <th>
                                    <fmt:message key="book.desc" />
                                </th>
                                <th>
                                    <fmt:message key="book.editor" />
                                </th>
                                <th>
                                    <fmt:message key="book.author" />
                                </th>
                                <th>
                                    <fmt:message key="book.date" />
                                </th>
                                <c:if test="${sessionScope.user.role == 'Admin'}">
                                    <th>
                                        <fmt:message key="book.actions" />
                                    </th>
                                </c:if>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="book" items="${listBook}">
                                <tr>
                                    <td>
                                        <c:out value="${book.isbn}" />
                                    </td>
                                    <td>
                                        <c:out value="${book.title}" />
                                    </td>
                                    <td>
                                        <c:out value="${book.description}" />
                                    </td>
                                    <td>
                                        <c:out value="${book.editor}" />
                                    </td>
                                    <td>
                                        <c:out value="${book.author.firstname} ${book.author.lastname}" />
                                    </td>
                                    <td>
                                        <fmt:formatDate value="${book.releaseDate}" pattern="yyyy-MM-dd" />
                                    </td>
                                    <c:if test="${sessionScope.user.role == 'Admin'}">
                                        <td>
                                            <a href="books?action=edit&id=<c:out value='${book.isbn}' />" class="btn">
                                                <fmt:message key="btn.edit" />
                                            </a>
                                            &nbsp;
                                            <c:set var="confirmMsg">
                                                <fmt:message key="confirm.delete" />
                                            </c:set>
                                            <a href="books?action=delete&id=<c:out value='${book.isbn}' />"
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