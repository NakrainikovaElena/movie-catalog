<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Каталог фильмов</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="container">
    <div class="container">
        <div class="tabs-buttons">
            <a href="${pageContext.request.contextPath}/add"
               class="tab-button ${pageContext.request.servletPath == '/add' ? 'active' : ''}">
                Добавить фильм
            </a>

            <a href="${pageContext.request.contextPath}/filters"
               class="tab-button ${pageContext.request.servletPath == '/filters' ? 'active' : ''}">
                Фильтры
            </a>
        </div>
    </div>

    <c:if test="${empty movies}">
        <p>Фильмы не найдены.</p>
    </c:if>

    <c:forEach var="movie" items="${movies}">
        <div class="movie-card">
            <div class="movie-title">
                    ${movie.title} (${movie.releaseYear})
            </div>

            <div class="movie-meta">
                <b>Жанр:</b> ${movie.genre.name} <br/>
                <b>Актёры:</b>
                <c:forEach var="actor" items="${movie.actors}" varStatus="status">
                    ${actor.name}<c:if test="${!status.last}">, </c:if>
                </c:forEach>
            </div>

            <p>${movie.description}</p>

            <div class="rating">
                Рейтинг: ${movie.rating}
            </div>

            <h1></h1>

            <form method="get" action="${pageContext.request.contextPath}/edit">
                <input type="hidden" name="id" value="${movie.id}">
                <button type="submit" class="button edit-button">Редактировать фильм</button>
            </form>

            <h1></h1>

            <form method="post" action="${pageContext.request.contextPath}/delete"
                  onsubmit="return confirm('Вы уверены, что хотите удалить фильм?');">
                <input type="hidden" name="id" value="${movie.id}">
                <button type="submit" class="button delete-button">Удалить фильм</button>
            </form>
        </div>
    </c:forEach>
</div>

</body>
</html>
