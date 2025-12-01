<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Đăng nhập - MovieApp" scope="request"/>

<%@ include file="includes/header.jsp" %>

<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-5 col-lg-4">
            <div class="card bg-dark border-secondary">
                <div class="card-body p-4">
                    <div class="text-center mb-4">
                        <i class="bi bi-person-circle display-4 text-danger"></i>
                        <h3 class="text-white mt-2">Đăng Nhập</h3>
                    </div>
                    
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger alert-dismissible fade show" role="alert">
                            <i class="bi bi-exclamation-circle me-2"></i>${error}
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>
                    
                    <c:if test="${not empty success}">
                        <div class="alert alert-success alert-dismissible fade show" role="alert">
                            <i class="bi bi-check-circle me-2"></i>${success}
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>
                    
                    <form action="${pageContext. request.contextPath}/login" method="post">
                        <input type="hidden" name="redirect" value="${redirect}">
                        
                        <div class="mb-3">
                            <label for="username" class="form-label text-white">Tên đăng nhập</label>
                            <div class="input-group">
                                <span class="input-group-text bg-secondary border-secondary">
                                    <i class="bi bi-person text-white"></i>
                                </span>
                                <input type="text" class="form-control bg-dark text-white border-secondary" 
                                       id="username" name="username" value="${username}" 
                                       placeholder="Nhập tên đăng nhập" required>
                            </div>
                        </div>
                        
                        <div class="mb-4">
                            <label for="password" class="form-label text-white">Mật khẩu</label>
                            <div class="input-group">
                                <span class="input-group-text bg-secondary border-secondary">
                                    <i class="bi bi-lock text-white"></i>
                                </span>
                                <input type="password" class="form-control bg-dark text-white border-secondary" 
                                       id="password" name="password" 
                                       placeholder="Nhập mật khẩu" required>
                            </div>
                        </div>
                        
                        <div class="d-grid">
                            <button type="submit" class="btn btn-danger btn-lg">
                                <i class="bi bi-box-arrow-in-right me-2"></i>Đăng nhập
                            </button>
                        </div>
                    </form>
                    
                    <hr class="border-secondary my-4">
                    
                    <div class="text-center">
                        <span class="text-muted">Chưa có tài khoản? </span>
                        <a href="${pageContext.request.contextPath}/register" class="text-danger ms-1">Đăng ký ngay</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>