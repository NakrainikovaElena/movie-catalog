<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Фильтры</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="container">

    <div class="movie-card">
        <h2>Фильтрация фильмов</h2>

        <form method="get"
              action="${pageContext.request.contextPath}/filters"
              class="form">

            <div class="group">
                <label>Название</label>
                <input type="text" name="title" value="${param.title}">
            </div>

            <div class="group">
                <label>Жанр</label>
                <select name="genreId">
                    <option value="">Все</option>
                    <c:forEach var="genre" items="${genres}">
                        <option value="${genre.id}"
                                <c:if test="${param.genreId == genre.id}">selected</c:if>>
                                ${genre.name}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="group">
                <label>Актёр</label>
                <select name="actorId">
                    <option value="">Все</option>
                    <c:forEach var="actor" items="${actors}">
                        <option value="${actor.id}"
                                <c:if test="${param.actorId == actor.id}">selected</c:if>>
                                ${actor.name}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="group">
                <button type="submit" class="button">
                    Фильтровать
                </button>

                <button type="button" class="button"
                        onclick="window.location.href='${pageContext.request.contextPath}/movies'">
                    Отмена
                </button>
            </div>

        </form>
    </div>

    <c:if test="${not empty param}">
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
    </c:if>

</div>

</body>
</html>
