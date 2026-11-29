<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><title>Đăng nhập</title></head>
<body>
    <h2>Đăng nhập hệ thống</h2>
    <c:if test="${param.registered != null}">
        <p style="color:green;">Đăng ký thành công! Vui lòng đăng nhập.</p>
    </c:if>
    <c:if test="${param.logout != null}">
        <p style="color:blue;">Bạn đã đăng xuất thành công.</p>
    </c:if>
    <c:if test="${not empty error}">
        <p style="color:red;">${error}</p>
    </c:if>
    <form action="/login" method="post">
        Tên đăng nhập: <input type="text" name="username" required><br><br>
        Mật khẩu: <input type="password" name="password" required><br><br>
        <button type="submit">Đăng nhập</button>
    </form>
    <p>Chưa có tài khoản? <a href="/register">Đăng ký tại đây</a></p>
</body>
</html>
