<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="${movie.name} - MovieApp" scope="request"/>

<%@ include file="includes/header.jsp" %>

<div class="container py-4">
    <!-- Breadcrumb -->
    <nav aria-label="breadcrumb" class="mb-4">
        <ol class="breadcrumb">
            <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/home" class="text-decoration-none">Trang chủ</a></li>
            <li class="breadcrumb-item active text-white" aria-current="page">${movie.name}</li>
        </ol>
    </nav>

    <div class="row">
        <!-- Poster -->
        <div class="col-lg-3 col-md-4 mb-4">
            <div class="movie-poster-detail position-relative">
                <c:set var="posterUrl" value="${not empty movie.posterUrl ? movie.posterUrl : 'https://placehold.co/300x450/141414/333333?text=No+Image'}"/>
                <img src="${posterUrl}" 
                     alt="<c:out value='${movie.name}'/>" 
                     class="img-fluid rounded-3 shadow-lg w-100"
                     onerror="this.onerror=null; this.src='https://placehold.co/300x450/141414/333333?text=No+Image';">
                
                <c:if test="${not empty movie. quality}">
                    <span class="position-absolute top-0 end-0 m-2 badge bg-warning text-dark">${movie.quality}</span>
                </c:if>
            </div>
            
            <!-- Action Buttons -->
            <div class="d-grid gap-2 mt-3">
                <a href="${pageContext.request.contextPath}/xem-phim/${movie.slug}" 
                   class="btn btn-danger btn-lg py-3">
                    <i class="bi bi-play-fill me-2"></i>Xem Phim
                </a>
                
                <c:choose>
                    <c:when test="${sessionScope.user != null}">
                        <button type="button" class="btn ${isFavorite eq true ? 'btn-danger' : 'btn-outline-danger'}" id="favoriteBtn"
                                data-slug="${movie.slug}"
                                data-name="<c:out value='${movie.name}'/>"
                                data-poster="<c:out value='${movie.posterUrl}'/>"
                                data-year="${movie.year}"
                                data-favorite="${isFavorite eq true ?  'true' : 'false'}">
                            <i class="bi ${isFavorite eq true ? 'bi-heart-fill' : 'bi-heart'} me-2"></i>
                            <span>${isFavorite eq true ? 'Đã yêu thích' : 'Yêu thích'}</span>
                        </button>
                    </c:when>
                    <c:otherwise>
                        <a href="${pageContext. request.contextPath}/login? redirect=/phim/${movie.slug}" 
                           class="btn btn-outline-secondary">
                            <i class="bi bi-heart me-2"></i>Đăng nhập để yêu thích
                        </a>
                    </c:otherwise>
                </c:choose>
                
                <c:if test="${not empty movie.trailerUrl}">
                    <a href="${movie.trailerUrl}" target="_blank" class="btn btn-outline-light">
                        <i class="bi bi-youtube me-2"></i>Xem Trailer
                    </a>
                </c:if>
            </div>
        </div>
        
        <!-- Info -->
        <div class="col-lg-9 col-md-8">
            <!-- Title -->
            <div class="mb-4">
                <h1 class="movie-title-detail text-white mb-2">
                    <c:out value="${movie.name}"/>
                </h1>
                <c:if test="${not empty movie. originName}">
                    <h5 class="text-muted mb-3">${movie.originName}</h5>
                </c:if>
                
                <!-- Badges -->
                <div class="d-flex flex-wrap gap-2">
                    <c:if test="${not empty movie.quality}">
                        <span class="badge bg-danger">${movie.quality}</span>
                    </c:if>
                    <c:if test="${not empty movie.lang}">
                        <span class="badge bg-info">${movie.lang}</span>
                    </c:if>
                    <c:if test="${not empty movie.episodeCurrent}">
                        <span class="badge bg-success">${movie.episodeCurrent}</span>
                    </c:if>
                    <c:if test="${movie.year > 0}">
                        <span class="badge bg-secondary">${movie.year}</span>
                    </c:if>
                </div>
            </div>
            
            <!-- Meta Info -->
            <div class="movie-meta-detail mb-4">
                <div class="row g-3">
                    <div class="col-sm-6">
                        <div class="d-flex">
                            <strong class="text-danger me-2"><i class="bi bi-clock me-1"></i>Thời lượng:</strong>
                            <span class="text-white">${not empty movie.time ? movie.time : 'Đang cập nhật'}</span>
                        </div>
                    </div>
                    <div class="col-sm-6">
                        <div class="d-flex">
                            <strong class="text-danger me-2"><i class="bi bi-broadcast me-1"></i>Trạng thái:</strong>
                            <span class="text-white">${not empty movie.status ? movie.status : 'Đang cập nhật'}</span>
                        </div>
                    </div>
                    
                    <!-- Categories -->
                    <c:if test="${not empty movie. categories}">
                        <div class="col-12">
                            <div class="d-flex flex-wrap align-items-start">
                                <strong class="text-danger me-2"><i class="bi bi-tag me-1"></i>Thể loại:</strong>
                                <div class="d-flex flex-wrap gap-1">
                                    <c:forEach items="${movie.categories}" var="cat" varStatus="status">
                                        <a href="${pageContext.request.contextPath}/the-loai/${cat.slug}" 
                                           class="badge bg-secondary text-decoration-none">
                                            ${cat.name}
                                        </a>
                                    </c:forEach>
                                </div>
                            </div>
                        </div>
                    </c:if>
                    
                    <!-- Countries -->
                    <c:if test="${not empty movie.countries}">
                        <div class="col-12">
                            <div class="d-flex flex-wrap align-items-start">
                                <strong class="text-danger me-2"><i class="bi bi-globe me-1"></i>Quốc gia:</strong>
                                <div class="d-flex flex-wrap gap-1">
                                    <c:forEach items="${movie. countries}" var="country" varStatus="status">
                                        <a href="${pageContext.request. contextPath}/quoc-gia/${country.slug}" 
                                           class="badge bg-secondary text-decoration-none">
                                            ${country.name}
                                        </a>
                                    </c:forEach>
                                </div>
                            </div>
                        </div>
                    </c:if>
                    
                    <!-- Directors -->
                    <c:if test="${not empty movie.directors}">
                        <div class="col-12">
                            <div class="d-flex flex-wrap">
                                <strong class="text-danger me-2"><i class="bi bi-camera-reels me-1"></i>Đạo diễn:</strong>
                                <span class="text-white">
                                    <c:forEach items="${movie.directors}" var="director" varStatus="status">
                                        ${director}<c:if test="${! status.last}">, </c:if>
                                    </c:forEach>
                                </span>
                            </div>
                        </div>
                    </c:if>
                    
                    <!-- Actors -->
                    <c:if test="${not empty movie.actors}">
                        <div class="col-12">
                            <div class="d-flex flex-wrap">
                                <strong class="text-danger me-2"><i class="bi bi-people me-1"></i>Diễn viên:</strong>
                                <span class="text-white-50">
                                    <c:forEach items="${movie.actors}" var="actor" varStatus="status" end="9">
                                        ${actor}<c:if test="${!status. last && status.index < 9}">, </c:if>
                                    </c:forEach>
                                    <c:if test="${fn:length(movie.actors) > 10}">... </c:if>
                                </span>
                            </div>
                        </div>
                    </c:if>
                </div>
            </div>
            
            <!-- Content -->
            <div class="movie-content mb-4">
                <h5 class="text-danger mb-3">
                    <i class="bi bi-file-text me-2"></i>Nội dung phim
                </h5>
                <p class="text-white-50 lh-lg">
                    ${not empty movie.content ? movie.content : 'Đang cập nhật nội dung... '}
                </p>
            </div>
            
            <!-- Episodes -->
            <c:if test="${not empty movie. episodes}">
                <div class="episodes-section">
                    <h5 class="text-danger mb-3">
                        <i class="bi bi-list-ol me-2"></i>Danh sách tập
                    </h5>
                    
                    <!-- Server Tabs -->
                    <c:if test="${fn:length(movie.episodes) > 1}">
                        <ul class="nav nav-tabs mb-0" id="serverTabs" role="tablist">
                            <c:forEach items="${movie.episodes}" var="server" varStatus="serverStatus">
                                <li class="nav-item" role="presentation">
                                    <button class="nav-link ${serverStatus.index == 0 ? 'active' : ''}" 
                                            id="server-tab-${serverStatus.index}" 
                                            data-bs-toggle="tab" 
                                            data-bs-target="#server-${serverStatus.index}" 
                                            type="button" role="tab">
                                        <i class="bi bi-hdd me-1"></i>${server. serverName}
                                    </button>
                                </li>
                            </c:forEach>
                        </ul>
                    </c:if>
                    
                    <!-- Tab Content -->
                    <div class="tab-content" id="serverTabContent">
                        <c:forEach items="${movie.episodes}" var="server" varStatus="serverStatus">
                            <div class="tab-pane fade ${serverStatus.index == 0 ? 'show active' : ''}" 
                                 id="server-${serverStatus.index}" role="tabpanel">
                                <div class="episode-list">
                                    <c:forEach items="${server.episodes}" var="ep">
                                        <a href="${pageContext.request.contextPath}/xem-phim/${movie.slug}? server=${serverStatus.index}&tap=${ep.slug}" 
                                           class="btn btn-outline-secondary btn-sm episode-btn">
                                            ${ep.name}
                                        </a>
                                    </c:forEach>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </div>
            </c:if>
        </div>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>