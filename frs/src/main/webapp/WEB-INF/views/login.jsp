<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head><title>Login</title></head>
<body>
  <h3>Login</h3>

  <form method="post" action="${pageContext.request.contextPath}/login">
    Username: <input name="username" />
    <br/>
    Password: <input type="password" name="password" />
    <br/>
    <button type="submit">Login</button>
  </form>

  <p style="color:red;">${error}</p>
</body>
</html>
