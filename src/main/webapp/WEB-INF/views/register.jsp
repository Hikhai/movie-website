<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Đăng ký - MovieApp" scope="request"/>

<%@ include file="includes/header.jsp" %>

<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-5">
            <div class="card bg-dark border-secondary">
                <div class="card-body p-4">
                    <div class="text-center mb-4">
                        <i class="bi bi-person-plus display-4 text-danger"></i>
                        <h3 class="text-white mt-2">Đăng Ký Tài Khoản</h3>
                    </div>
                    
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger alert-dismissible fade show" role="alert">
                            <i class="bi bi-exclamation-circle me-2"></i>${error}
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>
                    
                    <form action="${pageContext.request.contextPath}/register" method="post">
                        <div class="mb-3">
                            <label for="fullName" class="form-label text-white">Họ và tên</label>
                            <div class="input-group">
                                <span class="input-group-text bg-secondary border-secondary">
                                    <i class="bi bi-person-badge text-white"></i>
                                </span>
                                <input type="text" class="form-control bg-dark text-white border-secondary" 
                                       id="fullName" name="fullName" value="${fullName}" 
                                       placeholder="Nhập họ và tên">
                            </div>
                        </div>
                        
                        <div class="mb-3">
                            <label for="username" class="form-label text-white">Tên đăng nhập <span class="text-danger">*</span></label>
                            <div class="input-group">
                                <span class="input-group-text bg-secondary border-secondary">
                                    <i class="bi bi-person text-white"></i>
                                </span>
                                <input type="text" class="form-control bg-dark text-white border-secondary" 
                                       id="username" name="username" value="${username}" 
                                       placeholder="Nhập tên đăng nhập" required>
                            </div>
                        </div>
                        
                        <div class="mb-3">
                            <label for="email" class="form-label text-white">Email <span class="text-danger">*</span></label>
                            <div class="input-group">
                                <span class="input-group-text bg-secondary border-secondary">
                                    <i class="bi bi-envelope text-white"></i>
                                </span>
                                <input type="email" class="form-control bg-dark text-white border-secondary" 
                                       id="email" name="email" value="${email}" 
                                       placeholder="Nhập địa chỉ email" required>
                            </div>
                        </div>
                        
                        <div class="mb-3">
                            <label for="password" class="form-label text-white">Mật khẩu <span class="text-danger">*</span></label>
                            <div class="input-group">
                                <span class="input-group-text bg-secondary border-secondary">
                                    <i class="bi bi-lock text-white"></i>
                                </span>
                                <input type="password" class="form-control bg-dark text-white border-secondary" 
                                       id="password" name="password" 
                                       placeholder="Nhập mật khẩu (ít nhất 6 ký tự)" required minlength="6">
                            </div>
                        </div>
                        
                        <div class="mb-4">
                            <label for="confirmPassword" class="form-label text-white">Xác nhận mật khẩu <span class="text-danger">*</span></label>
                            <div class="input-group">
                                <span class="input-group-text bg-secondary border-secondary">
                                    <i class="bi bi-lock-fill text-white"></i>
                                </span>
                                <input type="password" class="form-control bg-dark text-white border-secondary" 
                                       id="confirmPassword" name="confirmPassword" 
                                       placeholder="Nhập lại mật khẩu" required>
                            </div>
                        </div>
                        
                        <div class="d-grid">
                            <button type="submit" class="btn btn-danger btn-lg">
                                <i class="bi bi-person-plus me-2"></i>Đăng ký
                            </button>
                        </div>
                    </form>
                    
                    <hr class="border-secondary my-4">
                    
                    <div class="text-center">
                        <span class="text-muted">Đã có tài khoản? </span>
                        <a href="${pageContext.request.contextPath}/login" class="text-danger ms-1">Đăng nhập</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>