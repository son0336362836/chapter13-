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
    <h1>Thanks for joining our email list</h1>

    <p>Here is the information that you entered:</p>

    <label>Email:</label>
    <span><c:out value='${user.email}'/></span><br>
    <label>First Name:</label>
    <span><c:out value='${user.firstName}'/></span><br>
    <label>Last Name:</label>
    <span><c:out value='${user.lastName}'/></span><br>

    <p>To enter another email address, click on the Back
       button in your browser or the Return button shown below.</p>

    <form action="${pageContext.request.contextPath}/emailList" method="get">
        <input type="hidden" name="action" value="join">
        <input type="submit" value="Return">
    </form>

    <p><a href="${pageContext.request.contextPath}/">Home</a></p>
</body>
</html>
