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
    <h1>Join our email list</h1>
    <p>To join our email list, enter your name and email address below.</p>
    <p><i><c:out value="${message}"/></i></p>

    <form action="${pageContext.request.contextPath}/emailList" method="post">
        <input type="hidden" name="action" value="add">

        <label class="pad_top">Email:</label>
        <input type="email" name="email" maxlength="100" value="<c:out value='${user.email}'/>" required><br>

        <label class="pad_top">First Name:</label>
        <input type="text" name="firstName" maxlength="50" value="<c:out value='${user.firstName}'/>" required><br>

        <label class="pad_top">Last Name:</label>
        <input type="text" name="lastName" maxlength="50" value="<c:out value='${user.lastName}'/>" required><br>

        <label>&nbsp;</label>
        <input type="submit" value="Join Now" class="margin_left">
    </form>

    <p><a href="${pageContext.request.contextPath}/">Home</a></p>
</body>
</html>
