<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="movie-card">
    <a href="${pageContext.request.contextPath}/phim/${movie.slug}">
        <div class="movie-poster">
            <img src="${not empty movie.posterUrl ? movie.posterUrl : (not empty movie.thumbUrl ? movie.thumbUrl : 'https://placehold.co/300x450/1a1a1a/666? text=No+Image')}" 
                 alt="<c:out value='${movie.name}'/>" 
                 loading="lazy"
                 onerror="this.onerror=null; this.src='https://placehold.co/300x450/1a1a1a/666? text=No+Image';">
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
            <h6 class="movie-title" title="<c:out value='${movie.name}'/>">
                <c:out value="${movie.name}"/>
            </h6>
            <div class="movie-meta">
                <span class="year">${movie.year > 0 ? movie.year : 'N/A'}</span>
            </div>
        </div>
    </a>
</div>