<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Lịch sử xem - MovieApp" scope="request"/>

<%@ include file="includes/header.jsp" %>

<div class="container py-4">
    <div class="section-header d-flex justify-content-between align-items-center mb-4">
        <div>
            <h3 class="text-white mb-0">
                <i class="bi bi-clock-history text-info me-2"></i>Lịch Sử Xem Phim
            </h3>
            <p class="text-muted mb-0">Các phim bạn đã xem gần đây</p>
        </div>
        <c:if test="${not empty histories}">
            <form action="${pageContext.request.contextPath}/history" method="post" 
                  onsubmit="return confirm('Bạn có chắc muốn xóa toàn bộ lịch sử? ');">
                <input type="hidden" name="action" value="clear">
                <button type="submit" class="btn btn-outline-danger btn-sm">
                    <i class="bi bi-trash me-1"></i>Xóa lịch sử
                </button>
            </form>
        </c:if>
    </div>
    
    <c:choose>
        <c:when test="${not empty histories}">
            <div class="row row-cols-2 row-cols-sm-3 row-cols-md-4 row-cols-lg-5 row-cols-xl-6 g-3">
                <c:forEach items="${histories}" var="history">
                    <div class="col">
                        <div class="movie-card">
                            <c:set var="historyUrl" value="${pageContext.request.contextPath}/xem-phim/${history.movieSlug}"/>
                            <c:if test="${not empty history.episodeSlug}">
                                <c:set var="historyUrl" value="${historyUrl}? tap=${history.episodeSlug}"/>
                            </c:if>
                            <a href="${historyUrl}" class="text-decoration-none">
                                <div class="movie-poster">
                                    <c:choose>
                                        <c:when test="${not empty history.moviePoster && fn:startsWith(history.moviePoster, 'http')}">
                                            <c:set var="historyPoster" value="${history.moviePoster}"/>
                                        </c:when>
                                        <c:when test="${not empty history.moviePoster}">
                                            <c:set var="historyPoster" value="https://phimimg.com/${history.moviePoster}"/>
                                        </c:when>
                                        <c:otherwise>
                                            <c:set var="historyPoster" value="https://placehold.co/300x450/1a1a1a/666666?text=No+Image"/>
                                        </c:otherwise>
                                    </c:choose>
                                    <img src="${historyPoster}" 
                                         alt="${history.movieName}"
                                         loading="lazy"
                                         onerror="this.onerror=null; this.src='https://placehold.co/300x450/1a1a1a/666666?text=No+Image';">
                                    <div class="movie-overlay">
                                        <i class="bi bi-play-circle-fill play-icon"></i>
                                    </div>
                                    <c:if test="${not empty history. episodeName}">
                                        <span class="episode-badge">${history.episodeName}</span>
                                    </c:if>
                                </div>
                                <div class="movie-info">
                                    <h6 class="movie-title" title="${history.movieName}">${history.movieName}</h6>
                                    <div class="movie-meta">
                                        <small class="text-muted">
                                            <i class="bi bi-clock me-1"></i>
                                            <fmt:formatDate value="${history. watchedAt}" pattern="dd/MM/yyyy HH:mm"/>
                                        </small>
                                    </div>
                                </div>
                            </a>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:when>
        <c:otherwise>
            <div class="text-center py-5">
                <i class="bi bi-clock-history display-1 text-muted"></i>
                <h4 class="text-muted mt-3">Chưa có lịch sử xem phim</h4>
                <p class="text-muted">Bắt đầu xem phim để lưu lịch sử</p>
                <a href="${pageContext.request.contextPath}/home" class="btn btn-danger">
                    <i class="bi bi-house me-2"></i>Khám phá phim
                </a>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<%@ include file="includes/footer.jsp" %>