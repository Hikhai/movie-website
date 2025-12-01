<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<! DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>404 - Không tìm thấy trang</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11. 1/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body { background-color: #141414; min-height: 100vh; display: flex; align-items: center; }
    </style>
</head>
<body>
    <div class="container text-center">
        <i class="bi bi-exclamation-triangle display-1 text-warning"></i>
        <h1 class="display-4 text-white mt-4">404</h1>
        <p class="lead text-muted">Trang bạn tìm kiếm không tồn tại</p>
        <a href="${pageContext.request.contextPath}/home" class="btn btn-danger btn-lg mt-3">
            <i class="bi bi-house me-2"></i>Về trang chủ
        </a>
    </div>
</body>
</html>