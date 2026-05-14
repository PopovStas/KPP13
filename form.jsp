<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Форма події</title>
</head>
<body>
<form action="events" method="post">
    <input type="hidden" name="id" value="${event.id}">
    <label>Назва: <input type="text" name="name" value="${event.name}"></label><br>
    <label>Місце: <input type="text" name="place" value="${event.place}"></label><br>
    <label>Дата: <input type="date" name="date" value="${event.date}"></label><br>
    <c:choose>
        <c:when test="${event == null}">
            <button type="submit" name="action" value="insert">Додати</button>
        </c:when>
        <c:otherwise>
            <button type="submit" name="action" value="update">Оновити</button>
        </c:otherwise>
    </c:choose>
</form>
</body>
</html>
