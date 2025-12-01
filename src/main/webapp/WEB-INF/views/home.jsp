<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="MovieApp - Xem Phim Online Miễn Phí" scope="request"/>

<%@ include file="includes/header.jsp" %>

<div class="container py-4">
    <!-- Hero Section - Đẹp hơn -->
    <div class="hero-section mb-5">
        <div class="row align-items-center">
            <div class="col-lg-8 col-md-10">
                <span class="badge bg-danger mb-3 px-3 py-2">
                    <i class="bi bi-stars me-1"></i> Miễn phí 100%
                </span>
                <h1 class="hero-title mb-3">
                    Trải Nghiệm Điện Ảnh<br>
                    <span class="text-gradient">Không Giới Hạn</span>
                </h1>
                <p class="hero-subtitle mb-4">
                    Khám phá hàng ngàn bộ phim bom tấn, series hot nhất, 
                    cập nhật liên tục mỗi ngày với chất lượng Full HD.
                </p>
                <div class="d-flex gap-3 flex-wrap">
                    <a href="${pageContext.request.contextPath}/danh-sach/phim-bo" class="btn btn-danger btn-lg px-4">
                        <i class="bi bi-play-fill me-2"></i>Xem Ngay
                    </a>
                    <a href="${pageContext.request.contextPath}/danh-sach/phim-le" class="btn btn-outline-light btn-lg px-4">
                        <i class="bi bi-collection-play me-2"></i>Phim Lẻ
                    </a>
                </div>
                
                <!-- Stats -->
                <div class="hero-stats mt-4 pt-4">
                    <div class="row g-4">
                        <div class="col-auto">
                            <div class="stat-item">
                                <div class="stat-number text-danger">10K+</div>
                                <div class="stat-label">Bộ phim</div>
                            </div>
                        </div>
                        <div class="col-auto">
                            <div class="stat-item">
                                <div class="stat-number text-danger">HD</div>
                                <div class="stat-label">Chất lượng</div>
                            </div>
                        </div>
                        <div class="col-auto">
                            <div class="stat-item">
                                <div class="stat-number text-danger">24/7</div>
                                <div class="stat-label">Cập nhật</div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Phim mới cập nhật -->
    <c:if test="${not empty latestMovies}">
        <section class="movie-section mb-5">
            <div class="section-header d-flex justify-content-between align-items-center mb-4">
                <h4 class="section-title mb-0">
                    <i class="bi bi-lightning-fill text-warning me-2"></i>
                    Phim Mới Cập Nhật
                </h4>
                <a href="${pageContext.request.contextPath}/danh-sach/phim-moi-cap-nhat" class="btn btn-outline-danger btn-sm">
                    Xem tất cả <i class="bi bi-arrow-right ms-1"></i>
                </a>
            </div>
            <div class="row row-cols-2 row-cols-sm-3 row-cols-md-4 row-cols-lg-5 row-cols-xl-6 g-3">
                <c:forEach items="${latestMovies}" var="movie" varStatus="status">
                    <c:if test="${status.index < 12}">
                        <div class="col">
                            <%@ include file="includes/movie-card.jsp" %>
                        </div>
                    </c:if>
                </c:forEach>
            </div>
        </section>
    </c:if>
    
    <!-- Phim Bộ -->
    <c:if test="${not empty seriesMovies}">
        <section class="movie-section mb-5">
            <div class="section-header d-flex justify-content-between align-items-center mb-4">
                <h4 class="section-title mb-0">
                    <i class="bi bi-collection-play text-primary me-2"></i>
                    Phim Bộ Đang Hot
                </h4>
                <a href="${pageContext.request.contextPath}/danh-sach/phim-bo" class="btn btn-outline-danger btn-sm">
                    Xem tất cả <i class="bi bi-arrow-right ms-1"></i>
                </a>
            </div>
            <div class="row row-cols-2 row-cols-sm-3 row-cols-md-4 row-cols-lg-5 row-cols-xl-6 g-3">
                <c:forEach items="${seriesMovies}" var="movie" varStatus="status">
                    <c:if test="${status.index < 12}">
                        <div class="col">
                            <%@ include file="includes/movie-card.jsp" %>
                        </div>
                    </c:if>
                </c:forEach>
            </div>
        </section>
    </c:if>
    
    <!-- Phim Lẻ -->
    <c:if test="${not empty singleMovies}">
        <section class="movie-section mb-5">
            <div class="section-header d-flex justify-content-between align-items-center mb-4">
                <h4 class="section-title mb-0">
                    <i class="bi bi-film text-success me-2"></i>
                    Phim Lẻ Hay
                </h4>
                <a href="${pageContext.request.contextPath}/danh-sach/phim-le" class="btn btn-outline-danger btn-sm">
                    Xem tất cả <i class="bi bi-arrow-right ms-1"></i>
                </a>
            </div>
            <div class="row row-cols-2 row-cols-sm-3 row-cols-md-4 row-cols-lg-5 row-cols-xl-6 g-3">
                <c:forEach items="${singleMovies}" var="movie" varStatus="status">
                    <c:if test="${status.index < 12}">
                        <div class="col">
                            <%@ include file="includes/movie-card.jsp" %>
                        </div>
                    </c:if>
                </c:forEach>
            </div>
        </section>
    </c:if>
    
    <!-- Hoạt Hình -->
    <c:if test="${not empty animeMovies}">
        <section class="movie-section mb-5">
            <div class="section-header d-flex justify-content-between align-items-center mb-4">
                <h4 class="section-title mb-0">
                    <i class="bi bi-emoji-smile text-info me-2"></i>
                    Hoạt Hình
                </h4>
                <a href="${pageContext.request. contextPath}/danh-sach/hoat-hinh" class="btn btn-outline-danger btn-sm">
                    Xem tất cả <i class="bi bi-arrow-right ms-1"></i>
                </a>
            </div>
            <div class="row row-cols-2 row-cols-sm-3 row-cols-md-4 row-cols-lg-5 row-cols-xl-6 g-3">
                <c:forEach items="${animeMovies}" var="movie" varStatus="status">
                    <c:if test="${status.index < 12}">
                        <div class="col">
                            <%@ include file="includes/movie-card.jsp" %>
                        </div>
                    </c:if>
                </c:forEach>
            </div>
        </section>
    </c:if>
</div>

<%@ include file="includes/footer.jsp" %>