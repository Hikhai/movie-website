<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Tìm kiếm: ${keyword} - MovieApp" scope="request"/>

<%@ include file="includes/header.jsp" %>

<div class="container py-4">
    <!-- Search Box -->
    <div class="search-box mb-4">
        <div class="row justify-content-center">
            <div class="col-md-8 col-lg-6">
                <form action="${pageContext.request.contextPath}/tim-kiem" method="get" class="search-form">
                    <div class="input-group input-group-lg">
                        <span class="input-group-text bg-dark border-danger">
                            <i class="bi bi-search text-danger"></i>
                        </span>
                        <input type="text" name="keyword" class="form-control bg-dark text-white border-danger" 
                               placeholder="Nhập tên phim, diễn viên..." 
                               value="<c:out value='${keyword}'/>" 
                               autofocus required>
                        <button class="btn btn-danger" type="submit">
                            <i class="bi bi-search me-1"></i>Tìm kiếm
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>
    
    <!-- Search Results Header -->
    <c:if test="${not empty keyword}">
        <div class="search-header mb-4">
            <h4 class="text-white mb-2">
                <i class="bi bi-search me-2"></i>Kết quả tìm kiếm: 
                <span class="text-danger">"<c:out value='${keyword}'/>"</span>
            </h4>
            <c:choose>
                <c:when test="${totalItems != null && totalItems > 0}">
                    <p class="text-muted mb-0">
                        <i class="bi bi-film me-1"></i>Tìm thấy <strong class="text-white">${totalItems}</strong> kết quả
                        <c:if test="${totalPages > 1}">
                            - Trang <strong class="text-white">${currentPage}</strong>/${totalPages}
                        </c:if>
                    </p>
                </c:when>
                <c:when test="${not empty movies}">
                    <p class="text-muted mb-0">
                        <i class="bi bi-film me-1"></i>Tìm thấy <strong class="text-white">${fn:length(movies)}</strong> kết quả
                    </p>
                </c:when>
            </c:choose>
        </div>
    </c:if>
    
    <!-- Search Results -->
    <c:choose>
        <c:when test="${not empty movies}">
            <div class="row row-cols-2 row-cols-sm-3 row-cols-md-4 row-cols-lg-5 row-cols-xl-6 g-3">
                <c:forEach items="${movies}" var="movie">
                    <div class="col">
                        <div class="movie-card">
                            <a href="${pageContext.request.contextPath}/phim/${movie.slug}" class="text-decoration-none">
                                <div class="movie-poster">
                                    <c:set var="posterUrl" value="${not empty movie.posterUrl ? movie.posterUrl : (not empty movie.thumbUrl ? movie.thumbUrl : 'https://placehold.co/300x450/1a1a1a/666666? text=No+Image')}"/>
                                    <img src="${posterUrl}" 
                                         alt="<c:out value='${movie. name}'/>" 
                                         loading="lazy"
                                         onerror="this.onerror=null; this.src='https://placehold.co/300x450/1a1a1a/666666?text=No+Image';">
                                    <div class="movie-overlay">
                                        <i class="bi bi-play-circle-fill play-icon"></i>
                                    </div>
                                    <c:if test="${not empty movie. episodeCurrent}">
                                        <span class="episode-badge">${movie.episodeCurrent}</span>
                                    </c:if>
                                    <c:if test="${not empty movie.quality}">
                                        <span class="quality-badge">${movie.quality}</span>
                                    </c:if>
                                </div>
                                <div class="movie-info">
                                    <h6 class="movie-title" title="<c:out value='${movie.name}'/>">${movie. name}</h6>
                                    <div class="movie-meta">
                                        <span class="year">${movie.year > 0 ? movie.year : 'N/A'}</span>
                                        <c:if test="${not empty movie.lang}">
                                            <span class="ms-2 badge bg-secondary">${movie.lang}</span>
                                        </c:if>
                                    </div>
                                </div>
                            </a>
                        </div>
                    </div>
                </c:forEach>
            </div>
            
            <!-- Pagination -->
            <c:if test="${totalPages != null && totalPages > 1}">
                <c:url var="searchUrl" value="/tim-kiem">
                    <c:param name="keyword" value="${keyword}"/>
                </c:url>
                <nav class="mt-5">
                    <ul class="pagination justify-content-center flex-wrap">
                        <%-- Previous button --%>
                        <c:if test="${currentPage > 1}">
                            <li class="page-item">
                                <a class="page-link" href="${searchUrl}&page=${currentPage - 1}">
                                    <i class="bi bi-chevron-left"></i> Trước
                                </a>
                            </li>
                        </c:if>
                        
                        <%-- First page --%>
                        <c:if test="${currentPage > 3}">
                            <li class="page-item">
                                <a class="page-link" href="${searchUrl}&page=1">1</a>
                            </li>
                            <c:if test="${currentPage > 4}">
                                <li class="page-item disabled"><span class="page-link">... </span></li>
                            </c:if>
                        </c:if>
                        
                        <%-- Page numbers --%>
                        <c:forEach begin="${currentPage > 2 ? currentPage - 2 : 1}" 
                                   end="${currentPage + 2 < totalPages ? currentPage + 2 : totalPages}" var="i">
                            <li class="page-item ${i == currentPage ? 'active' : ''}">
                                <a class="page-link" href="${searchUrl}&page=${i}">${i}</a>
                            </li>
                        </c:forEach>
                        
                        <%-- Last page --%>
                        <c:if test="${currentPage < totalPages - 2}">
                            <c:if test="${currentPage < totalPages - 3}">
                                <li class="page-item disabled"><span class="page-link">...</span></li>
                            </c:if>
                            <li class="page-item">
                                <a class="page-link" href="${searchUrl}&page=${totalPages}">${totalPages}</a>
                            </li>
                        </c:if>
                        
                        <%-- Next button --%>
                        <c:if test="${currentPage < totalPages}">
                            <li class="page-item">
                                <a class="page-link" href="${searchUrl}&page=${currentPage + 1}">
                                    Sau <i class="bi bi-chevron-right"></i>
                                </a>
                            </li>
                        </c:if>
                    </ul>
                </nav>
            </c:if>
        </c:when>
        
        <c:when test="${not empty keyword}">
            <!-- No results -->
            <div class="text-center py-5">
                <i class="bi bi-search display-1 text-muted"></i>
                <h4 class="text-white mt-3">Không tìm thấy kết quả</h4>
                <p class="text-muted">Không có phim nào khớp với từ khóa "<strong><c:out value='${keyword}'/></strong>"</p>
                <div class="mt-4">
                    <h6 class="text-white">Gợi ý:</h6>
                    <ul class="list-unstyled text-muted">
                        <li><i class="bi bi-check2 text-success me-2"></i>Kiểm tra lỗi chính tả</li>
                        <li><i class="bi bi-check2 text-success me-2"></i>Thử tìm với từ khóa ngắn hơn</li>
                        <li><i class="bi bi-check2 text-success me-2"></i>Sử dụng tên tiếng Anh hoặc tiếng Việt</li>
                    </ul>
                </div>
                <a href="${pageContext.request.contextPath}/home" class="btn btn-danger mt-3">
                    <i class="bi bi-house me-2"></i>Về trang chủ
                </a>
            </div>
        </c:when>
        
        <c:otherwise>
            <!-- Empty search -->
            <div class="text-center py-5">
                <i class="bi bi-search display-1 text-danger"></i>
                <h4 class="text-white mt-3">Tìm kiếm phim</h4>
                <p class="text-muted">Nhập tên phim, tên diễn viên hoặc từ khóa để tìm kiếm</p>
                
                <!-- Quick search suggestions -->
                <div class="mt-4">
                    <h6 class="text-white mb-3">Từ khóa phổ biến:</h6>
                    <div class="d-flex flex-wrap justify-content-center gap-2">
                        <a href="${pageContext.request.contextPath}/tim-kiem?keyword=hành động" class="btn btn-outline-secondary btn-sm">
                            <i class="bi bi-lightning me-1"></i>Hành động
                        </a>
                        <a href="${pageContext.request.contextPath}/tim-kiem?keyword=tình cảm" class="btn btn-outline-secondary btn-sm">
                            <i class="bi bi-heart me-1"></i>Tình cảm
                        </a>
                        <a href="${pageContext.request. contextPath}/tim-kiem? keyword=kinh dị" class="btn btn-outline-secondary btn-sm">
                            <i class="bi bi-emoji-dizzy me-1"></i>Kinh dị
                        </a>
                        <a href="${pageContext.request.contextPath}/tim-kiem?keyword=hài" class="btn btn-outline-secondary btn-sm">
                            <i class="bi bi-emoji-laughing me-1"></i>Hài
                        </a>
                        <a href="${pageContext.request.contextPath}/tim-kiem?keyword=marvel" class="btn btn-outline-secondary btn-sm">
                            <i class="bi bi-star me-1"></i>Marvel
                        </a>
                        <a href="${pageContext.request.contextPath}/tim-kiem?keyword=anime" class="btn btn-outline-secondary btn-sm">
                            <i class="bi bi-emoji-smile me-1"></i>Anime
                        </a>
                    </div>
                </div>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<%@ include file="includes/footer.jsp" %>