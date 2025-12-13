<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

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
                        <%@ include file="movie-card.jsp" %>
                    </div>
                </c:forEach>
            </div>
            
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
                                   end="${currentPage + 2 > totalPages ? totalPages : currentPage + 2}" var="i">
                            <li class="page-item ${i == currentPage ?  'active' : ''}">
                                <a class="page-link" href="${pageContext.request.contextPath}/the-loai/${categorySlug}?page=${i}">${i}</a>
                            </li>
                        </c:forEach>
                        
                        <c:if test="${currentPage < totalPages}">
                            <li class="page-item">
                                <a class="page-link" href="${pageContext.request.contextPath}/the-loai/${categorySlug}?page=${currentPage + 1}">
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