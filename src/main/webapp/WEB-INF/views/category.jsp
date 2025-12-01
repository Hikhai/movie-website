<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="${categoryName != null ? categoryName : 'Thể loại'} - MovieApp" scope="request"/>

<%@ include file="includes/header.jsp" %>

<div class="container py-4">
    <div class="section-header mb-4">
        <h3 class="text-white">
            <i class="bi bi-grid me-2"></i>${categoryName != null ? categoryName : 'Thể loại'}
        </h3>
    </div>
    
    <c:choose>
        <c:when test="${not empty movies}">
            <div class="row row-cols-2 row-cols-sm-3 row-cols-md-4 row-cols-lg-5 row-cols-xl-6 g-3">
                <c:forEach items="${movies}" var="movie">
                    <div class="col">
                        <div class="movie-card">
                            <a href="${pageContext. request. contextPath}/phim/${movie. slug}" class="text-decoration-none">
                                <div class="movie-poster">
                                    <img src="${not empty movie.posterUrl ? movie.posterUrl : (not empty movie.thumbUrl ? movie.thumbUrl : 'https://placehold.co/300x450/1a1a1a/666666?text=No+Image')}" 
                                         alt="${movie.name}" 
                                         loading="lazy"
                                         onerror="this.onerror=null; this.src='https://placehold.co/300x450/1a1a1a/666666?text=No+Image';">
                                    <div class="movie-overlay">
                                        <i class="bi bi-play-circle-fill play-icon"></i>
                                    </div>
                                    <c:if test="${not empty movie.episodeCurrent}">
                                        <span class="episode-badge">${movie.episodeCurrent}</span>
                                    </c:if>
                                    <c:if test="${not empty movie.quality}">
                                        <span class="quality-badge">${movie.quality}</span>
                                    </c:if>
                                </div>
                                <div class="movie-info">
                                    <h6 class="movie-title" title="${movie.name}">${movie.name}</h6>
                                    <div class="movie-meta">
                                        <span class="year">${movie.year > 0 ? movie.year : 'N/A'}</span>
                                    </div>
                                </div>
                            </a>
                        </div>
                    </div>
                </c:forEach>
            </div>
            
            <!-- Pagination -->
            <c:if test="${totalPages != null && totalPages > 1}">
                <nav class="mt-5">
                    <ul class="pagination justify-content-center">
                        <c:if test="${currentPage > 1}">
                            <li class="page-item">
                                <a class="page-link" href="${pageContext.request.contextPath}/the-loai/${categorySlug}?page=${currentPage - 1}">
                                    <i class="bi bi-chevron-left"></i>
                                </a>
                            </li>
                        </c:if>
                        
                        <c:forEach begin="${currentPage > 3 ? currentPage - 2 : 1}" 
                                   end="${currentPage + 2 > totalPages ?  totalPages : currentPage + 2}" var="i">
                            <li class="page-item ${i == currentPage ? 'active' : ''}">
                                <a class="page-link" href="${pageContext.request.contextPath}/the-loai/${categorySlug}?page=${i}">${i}</a>
                            </li>
                        </c:forEach>
                        
                        <c:if test="${currentPage < totalPages}">
                            <li class="page-item">
                                <a class="page-link icon" href="${pageContext.request.contextPath}/the-loai/${categorySlug}? page=${currentPage + 1}">
                                    <i class="bi bi-chevron-right"></i>
                                </a>
                            </li>
                        </c:if>
                    </ul>
                </nav>
            </c:if>
        </c:when>
        <c:otherwise>
            <div class="text-center py-5">
                <i class="bi bi-film display-1 text-muted"></i>
                <h4 class="text-muted mt-3">Không có phim nào</h4>
                <a href="${pageContext.request.contextPath}/home" class="btn btn-danger">
                    <i class="bi bi-house me-2"></i>Về trang chủ
                </a>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<%@ include file="includes/footer.jsp" %>