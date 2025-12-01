<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<! DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle != null ? pageTitle : 'MovieApp - Xem Phim Online'}</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <!-- Google Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <!-- Custom CSS -->
    <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
</head>
<body>
    <!-- Navbar -->
    <nav class="navbar navbar-expand-lg navbar-dark sticky-top">
        <div class="container">
            <a class="navbar-brand text-danger" href="${pageContext. request.contextPath}/home">
                <i class="bi bi-film me-2"></i>MovieApp
            </a>
            
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request. contextPath}/home">
                            <i class="bi bi-house-door me-1"></i>Trang chủ
                        </a>
                    </li>
                    
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                            <i class="bi bi-grid me-1"></i>Thể loại
                        </a>
                        <ul class="dropdown-menu dropdown-scroll">
                            <c:forEach items="${categories}" var="cat">
                                <li>
                                    <a class="dropdown-item" href="${pageContext.request.contextPath}/the-loai/${cat.slug}">${cat.name}</a>
                                </li>
                            </c:forEach>
                        </ul>
                    </li>
                    
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                            <i class="bi bi-globe me-1"></i>Quốc gia
                        </a>
                        <ul class="dropdown-menu dropdown-scroll">
                            <c:forEach items="${countries}" var="country">
                                <li>
                                    <a class="dropdown-item" href="${pageContext.request. contextPath}/quoc-gia/${country.slug}">${country.name}</a>
                                </li>
                            </c:forEach>
                        </ul>
                    </li>
                    
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext. request.contextPath}/danh-sach/phim-bo">
                            <i class="bi bi-collection-play me-1"></i>Phim Bộ
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/danh-sach/phim-le">
                            <i class="bi bi-play-circle me-1"></i>Phim Lẻ
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/danh-sach/hoat-hinh">
                            <i class="bi bi-emoji-smile me-1"></i>Hoạt Hình
                        </a>
                    </li>
                </ul>
                
                <!-- Search with Autocomplete -->
                <div class="search-container me-3">
                    <form action="${pageContext.request.contextPath}/tim-kiem" method="get" id="searchForm">
                        <div class="input-group">
                            <input type="text" name="keyword" id="searchInput" 
                                   class="form-control form-control-sm" 
                                   placeholder="Tìm phim..." 
                                   value="<c:out value='${keyword}'/>" 
                                   autocomplete="off" required>
                            <button class="btn btn-outline-danger btn-sm" type="submit">
                                <i class="bi bi-search"></i>
                            </button>
                        </div>
                    </form>
                    <!-- Dropdown gợi ý -->
                    <div class="search-suggestions" id="searchSuggestions"></div>
                </div>
                
                <!-- User Menu -->
                <ul class="navbar-nav">
                    <c:choose>
                        <c:when test="${sessionScope.user != null}">
                            <li class="nav-item dropdown">
                                <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                                    <i class="bi bi-person-circle me-1"></i>${sessionScope.user. username}
                                </a>
                                <ul class="dropdown-menu dropdown-menu-end">
                                    <li>
                                        <a class="dropdown-item" href="${pageContext.request.contextPath}/favorites">
                                            <i class="bi bi-heart me-2"></i>Phim yêu thích
                                        </a>
                                    </li>
                                    <li>
                                        <a class="dropdown-item" href="${pageContext.request.contextPath}/history">
                                            <i class="bi bi-clock-history me-2"></i>Lịch sử xem
                                        </a>
                                    </li>
                                    <li><hr class="dropdown-divider"></li>
                                    <li>
                                        <a class="dropdown-item text-danger" href="${pageContext. request.contextPath}/logout">
                                            <i class="bi bi-box-arrow-right me-2"></i>Đăng xuất
                                        </a>
                                    </li>
                                </ul>
                            </li>
                        </c:when>
                        <c:otherwise>
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext. request.contextPath}/login">
                                    <i class="bi bi-box-arrow-in-right me-1"></i>Đăng nhập
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="btn btn-danger btn-sm ms-2" href="${pageContext. request.contextPath}/register">
                                    Đăng ký
                                </a>
                            </li>
                        </c:otherwise>
                    </c:choose>
                </ul>
            </div>
        </div>
    </nav>
    
    <main>