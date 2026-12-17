<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css">
</head>
<body>
    <h1>The SQL Gateway</h1>
    <p>Enter an SQL statement and click the Execute button.</p>

    <p><b>SQL statement:</b></p>
    <form action="${pageContext.request.contextPath}/sqlGateway" method="post">
        <textarea name="sqlStatement" cols="60" rows="8"><c:out value='${sqlStatement}'/></textarea><br>
        <input type="submit" value="Execute">
    </form>

    <p><b>SQL result:</b></p>
    ${sqlResult}

    <p><a href="${pageContext.request.contextPath}/">Home</a></p>
</body>
</html>
