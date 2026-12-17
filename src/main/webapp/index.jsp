<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css">
</head>
<body>
    <h1>Database Applications</h1>

    <nav class="home-links">
        <a href="${pageContext.request.contextPath}/emailList">Email List (JPA)</a>
        <a href="${pageContext.request.contextPath}/sqlGateway">The SQL Gateway (JDBC)</a>
    </nav>
</body>
</html>
