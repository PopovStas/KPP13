<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Система обліку подій</title>
</head>
<body>
<h2>Список подій</h2>
<table border="1">
    <tr><th>ID</th><th>Назва</th><th>Місце</th><th>Дата</th><th>Дії</th></tr>
    <c:forEach var="ev" items="${events}">
        <tr>
            <td>${ev.id}</td>
            <td>${ev.name}</td>
            <td>${ev.place}</td>
            <td>${ev.date}</td>
            <td>
                <a href="events?action=edit&amp;id=${ev.id}">Редагувати</a>
                <a href="events?action=delete&amp;id=${ev.id}">Видалити</a>
            </td>
        </tr>
    </c:forEach>
</table>
<a href="events?action=edit">Додати нову подію</a>
</body>
</html>