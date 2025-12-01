<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Phim yêu thích - MovieApp" scope="request"/>

<%@ include file="includes/header.jsp" %>

<div class="container py-4">
    <div class="section-header mb-4">
        <h3 class="text-white">
            <i class="bi bi-heart-fill text-danger me-2"></i>Phim Yêu Thích
        </h3>
        <p class="text-muted">Danh sách phim bạn đã lưu (${fn:length(favorites)} phim)</p>
    </div>
    
    <c:choose>
        <c:when test="${not empty favorites}">
            <div class="row row-cols-2 row-cols-sm-3 row-cols-md-4 row-cols-lg-5 row-cols-xl-6 g-3">
                <c:forEach items="${favorites}" var="fav">
                    <div class="col">
                        <div class="movie-card">
                            <a href="${pageContext.request.contextPath}/phim/${fav.movieSlug}" class="text-decoration-none">
                                <div class="movie-poster">
                                    <c:choose>
                                        <c:when test="${not empty fav.moviePoster && fn:startsWith(fav.moviePoster, 'http')}">
                                            <c:set var="favPoster" value="${fav. moviePoster}"/>
                                        </c:when>
                                        <c:when test="${not empty fav.moviePoster}">
                                            <c:set var="favPoster" value="https://phimimg.com/${fav.moviePoster}"/>
                                        </c:when>
                                        <c:otherwise>
                                            <c:set var="favPoster" value="https://placehold.co/300x450/1a1a1a/666666?text=No+Image"/>
                                        </c:otherwise>
                                    </c:choose>
                                    <img src="${favPoster}" 
                                         alt="${fav.movieName}"
                                         loading="lazy"
                                         onerror="this.onerror=null; this.src='https://placehold.co/300x450/1a1a1a/666666?text=No+Image';">
                                    <div class="movie-overlay">
                                        <i class="bi bi-play-circle-fill play-icon"></i>
                                    </div>
                                </div>
                                <div class="movie-info">
                                    <h6 class="movie-title" title="${fav.movieName}">${fav.movieName}</h6>
                                    <div class="movie-meta">
                                        <span class="year">${fav.movieYear > 0 ? fav.movieYear : 'N/A'}</span>
                                    </div>
                                </div>
                            </a>
                            <button class="btn btn-sm btn-outline-danger w-100 mt-2 remove-favorite"
                                    data-slug="${fav.movieSlug}">
                                <i class="bi bi-heart-fill me-1"></i>Bỏ yêu thích
                            </button>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:when>
        <c:otherwise>
            <div class="text-center py-5">
                <i class="bi bi-heart display-1 text-muted"></i>
                <h4 class="text-muted mt-3">Chưa có phim yêu thích</h4>
                <p class="text-muted">Hãy thêm phim vào danh sách yêu thích của bạn</p>
                <a href="${pageContext.request.contextPath}/home" class="btn btn-danger">
                    <i class="bi bi-house me-2"></i>Khám phá phim
                </a>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<%@ include file="includes/footer.jsp" %>