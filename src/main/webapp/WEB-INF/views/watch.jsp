<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Xem ${movie.name} - MovieApp" scope="request"/>

<%@ include file="includes/header.jsp" %>

<div class="container-fluid py-3">
    <div class="row g-3">
        <!-- Video Player -->
        <div class="col-lg-9">
            <!-- Breadcrumb -->
            <nav aria-label="breadcrumb" class="mb-3">
                <ol class="breadcrumb mb-0">
                    <li class="breadcrumb-item"><a href="${pageContext.request. contextPath}/home" class="text-decoration-none">Trang chủ</a></li>
                    <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/phim/${movie.slug}" class="text-decoration-none">${movie.name}</a></li>
                    <li class="breadcrumb-item active text-white">Đang xem</li>
                </ol>
            </nav>
            
            <div class="video-container mb-3">
                <%-- Tìm video URL --%>
                <c:set var="currentServer" value="${param.server != null ? param.server : '0'}"/>
                <c:set var="currentEpisode" value="${param.tap}"/>
                <c:set var="videoUrl" value=""/>
                <c:set var="currentEpName" value="Tập 1"/>
                <c:set var="currentServerName" value=""/>
                <c:set var="firstEpSlug" value=""/>
                
                <c:if test="${not empty movie.episodes}">
                    <c:forEach items="${movie.episodes}" var="server" varStatus="serverStatus">
                        <c:if test="${serverStatus.index == currentServer}">
                            <c:set var="currentServerName" value="${server.serverName}"/>
                            <c:forEach items="${server.episodes}" var="ep" varStatus="epStatus">
                                <c:if test="${epStatus.index == 0}">
                                    <c:set var="firstEpSlug" value="${ep.slug}"/>
                                </c:if>
                                <c:choose>
                                    <c:when test="${not empty currentEpisode && ep.slug == currentEpisode}">
                                        <c:set var="videoUrl" value="${ep.linkEmbed}"/>
                                        <c:set var="currentEpName" value="${ep.name}"/>
                                    </c:when>
                                    <c:when test="${empty currentEpisode && epStatus.index == 0}">
                                        <c:set var="videoUrl" value="${ep.linkEmbed}"/>
                                        <c:set var="currentEpName" value="${ep.name}"/>
                                        <c:set var="currentEpisode" value="${ep.slug}"/>
                                    </c:when>
                                </c:choose>
                            </c:forEach>
                        </c:if>
                    </c:forEach>
                </c:if>
                
                <div class="ratio ratio-16x9">
                    <c:choose>
                        <c:when test="${not empty videoUrl}">
                            <iframe src="${videoUrl}" 
                                    allowfullscreen 
                                    frameborder="0" 
                                    allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture"
                                    class="rounded-3">
                            </iframe>
                        </c:when>
                        <c:otherwise>
                            <div class="d-flex align-items-center justify-content-center bg-dark rounded-3">
                                <div class="text-center p-5">
                                    <i class="bi bi-exclamation-triangle display-1 text-warning mb-3"></i>
                                    <h4 class="text-white">Không thể tải video</h4>
                                    <p class="text-muted">Vui lòng chọn server khác hoặc thử lại sau</p>
                                </div>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
            
            <!-- Movie Info -->
            <div class="movie-watch-info mb-4">
                <div class="d-flex flex-wrap align-items-center gap-2 mb-2">
                    <h4 class="text-white mb-0">${movie.name}</h4>
                    <span class="text-muted">-</span>
                    <span class="text-danger fw-semibold">${currentEpName}</span>
                </div>
                <div class="d-flex flex-wrap align-items-center gap-2">
                    <c:if test="${not empty movie.originName}">
                        <span class="text-muted">${movie.originName}</span>
                    </c:if>
                    <c:if test="${not empty currentServerName}">
                        <span class="badge bg-danger">${currentServerName}</span>
                    </c:if>
                </div>
            </div>
            
            <!-- Server Selection -->
            <c:if test="${fn:length(movie.episodes) > 1}">
                <div class="server-selection mb-4">
                    <h6 class="text-white mb-3"><i class="bi bi-hdd-stack me-2"></i>Chọn Server:</h6>
                    <div class="d-flex flex-wrap gap-2">
                        <c:forEach items="${movie.episodes}" var="server" varStatus="serverStatus">
                            <a href="${pageContext.request.contextPath}/xem-phim/${movie.slug}?server=${serverStatus.index}" 
                               class="btn ${serverStatus.index == currentServer ?  'btn-danger' : 'btn-outline-secondary'}">
                                <i class="bi bi-hdd me-1"></i>${server.serverName}
                            </a>
                        </c:forEach>
                    </div>
                </div>
            </c:if>
            
            <!-- Episode List Mobile -->
            <div class="d-lg-none mb-4">
                <div class="episodes-section">
                    <h6 class="text-danger mb-3"><i class="bi bi-list-ol me-2"></i>Danh sách tập</h6>
                    <c:forEach items="${movie.episodes}" var="server" varStatus="serverStatus">
                        <c:if test="${serverStatus.index == currentServer}">
                            <div class="episode-list">
                                <c:forEach items="${server.episodes}" var="ep">
                                    <c:set var="isActive" value="${ep.slug == currentEpisode}"/>
                                    <a href="${pageContext.request.contextPath}/xem-phim/${movie.slug}?server=${serverStatus.index}&tap=${ep.slug}" 
                                       class="btn btn-sm ${isActive ? 'btn-danger' : 'btn-outline-secondary'} episode-btn">
                                        ${ep.name}
                                    </a>
                                </c:forEach>
                            </div>
                        </c:if>
                    </c:forEach>
                </div>
            </div>
            
            <!-- Movie Description -->
            <div class="card bg-dark border-secondary">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-start mb-3">
                        <h5 class="card-title text-danger mb-0">
                            <i class="bi bi-info-circle me-2"></i>Thông tin phim
                        </h5>
                        <a href="${pageContext.request.contextPath}/phim/${movie.slug}" class="btn btn-outline-danger btn-sm">
                            <i class="bi bi-arrow-right me-1"></i>Chi tiết
                        </a>
                    </div>
                    <p class="card-text text-white-50 mb-0">
                        ${not empty movie. content ? movie.content : 'Đang cập nhật... '}
                    </p>
                </div>
            </div>
        </div>
        
        <!-- Sidebar -->
        <div class="col-lg-3 d-none d-lg-block">
            <div class="episode-sidebar">
                <h5 class="text-danger mb-3">
                    <i class="bi bi-list-ol me-2"></i>Danh sách tập
                </h5>
                
                <!-- Server tabs -->
                <c:if test="${fn:length(movie.episodes) > 1}">
                    <div class="mb-3">
                        <c:forEach items="${movie.episodes}" var="server" varStatus="serverStatus">
                            <a href="${pageContext.request.contextPath}/xem-phim/${movie.slug}?server=${serverStatus.index}" 
                               class="btn btn-sm w-100 mb-2 ${serverStatus.index == currentServer ?  'btn-danger' : 'btn-outline-secondary'}">
                                <i class="bi bi-hdd me-1"></i>${server. serverName}
                            </a>
                        </c:forEach>
                    </div>
                    <hr class="border-secondary">
                </c:if>
                
                <!-- Episode list -->
                <div class="episode-list-sidebar">
                    <c:forEach items="${movie.episodes}" var="server" varStatus="serverStatus">
                        <c:if test="${serverStatus.index == currentServer}">
                            <c:forEach items="${server.episodes}" var="ep">
                                <c:set var="isActive" value="${ep.slug == currentEpisode}"/>
                                <a href="${pageContext.request. contextPath}/xem-phim/${movie.slug}?server=${serverStatus.index}&tap=${ep.slug}" 
                                   class="episode-item ${isActive ? 'active' : ''}">
                                    <i class="bi ${isActive ? 'bi-play-fill' : 'bi-play-circle'} me-2"></i>${ep.name}
                                </a>
                            </c:forEach>
                        </c:if>
                    </c:forEach>
                </div>
            </div>
        </div>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>