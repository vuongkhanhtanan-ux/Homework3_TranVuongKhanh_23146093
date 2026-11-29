<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><title>Trang chủ</title></head>
<body>
    <h1>Chào mừng đến với ứng dụng Spring Boot</h1>
    <c:choose>
        <c:when test="${not empty user}">
            <p>Xin chào, <strong>${user.fullName}</strong> (${user.username})!</p>
            <a href="/logout">Đăng xuất</a>
        </c:when>
        <c:otherwise>
            <p>Bạn chưa đăng nhập.</p>
            <a href="/login">Đăng nhập</a> | <a href="/register">Đăng ký</a>
        </c:otherwise>
    </c:choose>
</body>
</html>
