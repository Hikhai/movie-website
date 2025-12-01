<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    </main>
    
    <!-- Footer -->
    <footer class="footer text-white py-5 mt-5">
        <div class="container">
            <div class="row g-4">
                <div class="col-lg-4 col-md-6">
                    <div class="mb-4">
                        <a href="${pageContext.request.contextPath}/home" class="text-decoration-none">
                            <h4 class="text-danger fw-bold mb-3">
                                <i class="bi bi-film me-2"></i>MovieApp
                            </h4>
                        </a>
                        <p class="text-muted mb-3">
                            Website xem phim online miễn phí với kho phim khổng lồ, 
                            chất lượng cao, cập nhật nhanh chóng mỗi ngày. 
                        </p>
                        <div class="d-flex gap-2">
                            <a href="#" class="btn btn-outline-secondary btn-sm rounded-circle">
                                <i class="bi bi-facebook"></i>
                            </a>
                            <a href="#" class="btn btn-outline-secondary btn-sm rounded-circle">
                                <i class="bi bi-telegram"></i>
                            </a>
                            <a href="#" class="btn btn-outline-secondary btn-sm rounded-circle">
                                <i class="bi bi-twitter"></i>
                            </a>
                        </div>
                    </div>
                </div>
                
                <div class="col-lg-2 col-md-6 col-6">
                    <h6 class="text-white mb-3">Danh mục</h6>
                    <ul class="list-unstyled">
                        <li><a href="${pageContext. request. contextPath}/danh-sach/phim-bo">Phim Bộ</a></li>
                        <li><a href="${pageContext.request. contextPath}/danh-sach/phim-le">Phim Lẻ</a></li>
                        <li><a href="${pageContext.request.contextPath}/danh-sach/hoat-hinh">Hoạt Hình</a></li>
                        <li><a href="${pageContext. request.contextPath}/danh-sach/tv-shows">TV Shows</a></li>
                    </ul>
                </div>
                
                <div class="col-lg-2 col-md-6 col-6">
                    <h6 class="text-white mb-3">Quốc gia</h6>
                    <ul class="list-unstyled">
                        <li><a href="${pageContext.request.contextPath}/quoc-gia/viet-nam">Việt Nam</a></li>
                        <li><a href="${pageContext.request.contextPath}/quoc-gia/han-quoc">Hàn Quốc</a></li>
                        <li><a href="${pageContext.request.contextPath}/quoc-gia/trung-quoc">Trung Quốc</a></li>
                        <li><a href="${pageContext.request.contextPath}/quoc-gia/au-my">Âu Mỹ</a></li>
                        <li><a href="${pageContext.request.contextPath}/quoc-gia/nhat-ban">Nhật Bản</a></li>
                    </ul>
                </div>
                
                <div class="col-lg-2 col-md-6 col-6">
                    <h6 class="text-white mb-3">Thể loại</h6>
                    <ul class="list-unstyled">
                        <li><a href="${pageContext. request.contextPath}/the-loai/hanh-dong">Hành Động</a></li>
                        <li><a href="${pageContext.request.contextPath}/the-loai/tinh-cam">Tình Cảm</a></li>
                        <li><a href="${pageContext.request.contextPath}/the-loai/hai-huoc">Hài Hước</a></li>
                        <li><a href="${pageContext.request.contextPath}/the-loai/kinh-di">Kinh Dị</a></li>
                        <li><a href="${pageContext. request.contextPath}/the-loai/vien-tuong">Viễn Tưởng</a></li>
                    </ul>
                </div>
                
                <div class="col-lg-2 col-md-6 col-6">
                    <h6 class="text-white mb-3">Hỗ trợ</h6>
                    <ul class="list-unstyled">
                        <li><a href="#">Liên hệ</a></li>
                        <li><a href="#">Điều khoản</a></li>
                        <li><a href="#">Bảo mật</a></li>
                        <li><a href="#">FAQ</a></li>
                    </ul>
                </div>
            </div>
            
            <hr class="my-4 border-secondary">
            
            <div class="row align-items-center">
                <div class="col-md-6 text-center text-md-start">
                    <p class="text-muted mb-0 small">
                        &copy; 2025 MovieApp. All rights reserved.
                    </p>
                </div>
                <div class="col-md-6 text-center text-md-end">
                    <p class="text-muted mb-0 small">
                        <i class="bi bi-heart-fill text-danger"></i> Dữ liệu từ KKPhim API
                    </p>
                </div>
            </div>
        </div>
    </footer>
    
    <!-- Back to Top Button -->
    <button type="button" class="btn btn-danger btn-back-to-top" id="backToTop" title="Lên đầu trang">
        <i class="bi bi-chevron-up"></i>
    </button>
    
    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <!-- Custom JS -->
    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
    
    <script>
        // Back to top button
        const backToTop = document.getElementById('backToTop');
        window.addEventListener('scroll', () => {
            if (window.pageYOffset > 300) {
                backToTop. classList.add('show');
            } else {
                backToTop. classList.remove('show');
            }
        });
        backToTop.addEventListener('click', () => {
            window.scrollTo({ top: 0, behavior: 'smooth' });
        });
    </script>
</body>
</html>