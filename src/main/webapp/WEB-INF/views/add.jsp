<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Добавить фильм</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="container">

    <div class="movie-card">
        <h2>Добавить фильм</h2>

        <form method="post" action="${pageContext.request.contextPath}/add"
              class="form">

            <div class="group">
                <label>Название фильма</label>
                <input type="text" name="title" required>
            </div>

            <div class="group">
                <label>Год выпуска</label>
                <input type="number" name="releaseYear" min="1900" max="2100" required>
            </div>

            <div class="group">
                <label>Жанр</label>
                <select name="genreId" required>
                    <option value="">Выберите жанр</option>
                    <c:forEach var="genre" items="${genres}">
                        <option value="${genre.id}">${genre.name}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="group">
                <label>Актёры</label>
                <select name="actorIds" multiple size="5" required>
                    <c:forEach var="actor" items="${actors}">
                        <option value="${actor.id}">${actor.name}</option>
                    </c:forEach>
                </select>
                <small class="hint">Для выбора нескольких актёров зажмите Ctrl (или Cmd на Mac)</small>
            </div>

            <div class="group">
                <label>Описание</label>
                <textarea name="description" rows="4"></textarea>
            </div>

            <div class="group">
                <label>Рейтинг</label>
                <input type="number" name="rating"
                       step="0.1" min="0" max="10">
            </div>

            <div class="group">
                <button type="submit" class="button">
                    Добавить фильм
                </button>

                <button type="button" class="button" onclick="window.location.href='${pageContext.request.contextPath}/movies'">
                    Отмена
                </button>
            </div>

        </form>

    </div>

</div>

</body>
</html>
