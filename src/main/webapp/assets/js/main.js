// ===== MAIN JAVASCRIPT =====

document.addEventListener('DOMContentLoaded', function() {
    initSearchAutocomplete();
    initFavoriteButton();
    initRemoveFavorite();
    initBackToTop();
});

// ===== SEARCH AUTOCOMPLETE =====
function initSearchAutocomplete() {
    const searchInput = document.getElementById('searchInput');
    const suggestions = document.getElementById('searchSuggestions');
    
    if (!searchInput || !suggestions) return;
    
    let debounceTimer;
    let currentRequest = null;
    
    searchInput.addEventListener('input', function() {
        const keyword = this.value. trim();
        
        clearTimeout(debounceTimer);
        
        if (keyword. length < 2) {
            suggestions. classList.remove('show');
            suggestions.innerHTML = '';
            return;
        }
        
        // Debounce 300ms
        debounceTimer = setTimeout(() => {
            searchMovies(keyword);
        }, 300);
    });
    
    // Ẩn khi click ra ngoài
    document.addEventListener('click', function(e) {
        if (!e.target.closest('.search-container')) {
            suggestions.classList.remove('show');
        }
    });
    
    // Hiện lại khi focus vào input
    searchInput. addEventListener('focus', function() {
        if (suggestions.innerHTML && this.value.trim(). length >= 2) {
            suggestions. classList.add('show');
        }
    });
    
    function searchMovies(keyword) {
        const contextPath = getContextPath();
        
        // Hiện loading
        suggestions.innerHTML = '<div class="search-loading"><span class="spinner-border spinner-border-sm me-2"></span>Đang tìm... </div>';
        suggestions.classList.add('show');
        
        // Cancel request cũ
        if (currentRequest) {
            currentRequest.abort();
        }
        
        const controller = new AbortController();
        currentRequest = controller;
        
        fetch(`${contextPath}/api/search?keyword=${encodeURIComponent(keyword)}`, {
            signal: controller.signal
        })
        .then(response => response.json())
        . then(movies => {
            if (movies. length === 0) {
                suggestions.innerHTML = '<div class="search-no-results"><i class="bi bi-search me-2"></i>Không tìm thấy phim</div>';
                return;
            }
            
            let html = '';
            movies.forEach(movie => {
                const poster = movie.posterUrl || movie.thumbUrl || 'https://placehold.co/45x65/1a1a1a/666? text=No';
                const year = movie.year > 0 ? movie.year : '';
                const episode = movie.episodeCurrent || '';
                
                html += `
                    <a href="${contextPath}/phim/${movie.slug}" class="suggestion-item">
                        <img src="${poster}" alt="${movie.name}" onerror="this.src='https://placehold.co/45x65/1a1a1a/666?text=No'">
                        <div class="suggestion-info">
                            <div class="suggestion-title">${movie.name}</div>
                            <div class="suggestion-meta">
                                ${year ?  year : ''}
                                ${episode ? ' • ' + episode : ''}
                            </div>
                        </div>
                    </a>
                `;
            });
            
            // Thêm link xem tất cả
            html += `<a href="${contextPath}/tim-kiem? keyword=${encodeURIComponent(keyword)}" class="search-view-all">
                <i class="bi bi-search me-2"></i>Xem tất cả kết quả
            </a>`;
            
            suggestions.innerHTML = html;
        })
        .catch(error => {
            if (error.name !== 'AbortError') {
                console.error('Search error:', error);
                suggestions. innerHTML = '<div class="search-no-results">Có lỗi xảy ra</div>';
            }
        });
    }
}

// ===== FAVORITE BUTTON =====
function initFavoriteButton() {
    const favoriteBtn = document.getElementById('favoriteBtn');
    if (!favoriteBtn) return;
    
    favoriteBtn.addEventListener('click', function(e) {
        e.preventDefault();
        
        const slug = this.dataset.slug;
        const name = this.dataset.name;
        const poster = this.dataset.poster;
        const year = this.dataset. year;
        const isFavorite = this.dataset.favorite === 'true';
        const action = isFavorite ? 'remove' : 'add';
        
        this.disabled = true;
        const originalHtml = this.innerHTML;
        this.innerHTML = '<span class="spinner-border spinner-border-sm me-2"></span>Đang xử lý...';
        
        const formData = new URLSearchParams();
        formData.append('action', action);
        formData. append('slug', slug);
        formData.append('name', name || '');
        formData.append('poster', poster || '');
        formData.append('year', year || '0');
        
        fetch(getContextPath() + '/favorites', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: formData. toString()
        })
        . then(response => response.json())
        .then(data => {
            if (data.success) {
                if (action === 'add') {
                    this.dataset.favorite = 'true';
                    this.innerHTML = '<i class="bi bi-heart-fill me-2"></i><span>Đã yêu thích</span>';
                    this.classList.remove('btn-outline-danger');
                    this.classList. add('btn-danger');
                } else {
                    this.dataset.favorite = 'false';
                    this. innerHTML = '<i class="bi bi-heart me-2"></i><span>Yêu thích</span>';
                    this. classList.remove('btn-danger');
                    this.classList.add('btn-outline-danger');
                }
                showToast(data.message, 'success');
            } else {
                this.innerHTML = originalHtml;
                showToast(data.message || 'Có lỗi xảy ra', 'error');
            }
        })
        .catch(error => {
            this.innerHTML = originalHtml;
            showToast('Có lỗi xảy ra', 'error');
        })
        .finally(() => {
            this.disabled = false;
        });
    });
}

// ===== REMOVE FAVORITE =====
function initRemoveFavorite() {
    document.querySelectorAll('.remove-favorite').forEach(btn => {
        btn.addEventListener('click', function(e) {
            e.preventDefault();
            
            const slug = this.dataset. slug;
            const card = this.closest('.col');
            
            if (! confirm('Bạn có chắc muốn xóa phim này khỏi danh sách yêu thích?')) {
                return;
            }
            
            this.disabled = true;
            this.innerHTML = '<span class="spinner-border spinner-border-sm"></span>';
            
            const formData = new URLSearchParams();
            formData.append('action', 'remove');
            formData.append('slug', slug);
            
            fetch(getContextPath() + '/favorites', {
                method: 'POST',
                headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                body: formData.toString()
            })
            .then(response => response.json())
            . then(data => {
                if (data.success) {
                    card.style.transition = 'all 0.3s ease';
                    card.style.transform = 'scale(0.8)';
                    card.style.opacity = '0';
                    
                    setTimeout(() => {
                        card.remove();
                        showToast(data.message, 'success');
                        
                        const container = document.querySelector('.row.row-cols-2');
                        if (container && container.children.length === 0) {
                            location.reload();
                        }
                    }, 300);
                } else {
                    this.disabled = false;
                    this. innerHTML = '<i class="bi bi-heart-fill me-1"></i>Bỏ yêu thích';
                    showToast(data.message || 'Có lỗi xảy ra', 'error');
                }
            })
            .catch(error => {
                this.disabled = false;
                this.innerHTML = '<i class="bi bi-heart-fill me-1"></i>Bỏ yêu thích';
                showToast('Có lỗi xảy ra', 'error');
            });
        });
    });
}

// ===== BACK TO TOP =====
function initBackToTop() {
    const btn = document.getElementById('backToTop');
    if (!btn) return;
    
    window.addEventListener('scroll', () => {
        if (window. pageYOffset > 300) {
            btn.classList.add('show');
        } else {
            btn.classList.remove('show');
        }
    });
    
    btn.addEventListener('click', () => {
        window.scrollTo({ top: 0, behavior: 'smooth' });
    });
}

// ===== TOAST =====
function showToast(message, type = 'info') {
    let container = document.querySelector('.toast-container');
    if (!container) {
        container = document.createElement('div');
        container.className = 'toast-container position-fixed bottom-0 end-0 p-3';
        document.body.appendChild(container);
    }
    
    const toastId = 'toast-' + Date.now();
    const bgClass = type === 'success' ?  'bg-success' : (type === 'error' ? 'bg-danger' : 'bg-info');
    const icon = type === 'success' ?  'check-circle-fill' : (type === 'error' ? 'exclamation-circle-fill' : 'info-circle-fill');
    
    const toastHtml = `
        <div id="${toastId}" class="toast align-items-center text-white ${bgClass} border-0" role="alert">
            <div class="d-flex">
                <div class="toast-body d-flex align-items-center gap-2">
                    <i class="bi bi-${icon}"></i>
                    <span>${message}</span>
                </div>
                <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast"></button>
            </div>
        </div>
    `;
    
    container.insertAdjacentHTML('beforeend', toastHtml);
    
    const toastElement = document.getElementById(toastId);
    const toast = new bootstrap.Toast(toastElement, { delay: 3000 });
    toast.show();
    
    toastElement.addEventListener('hidden.bs.toast', () => toastElement.remove());
}

// ===== GET CONTEXT PATH =====
function getContextPath() {
    const path = window.location.pathname;
    const contextPath = path.substring(0, path.indexOf('/', 1));
    return contextPath || '';
}

// ===== IMAGE ERROR HANDLER =====
document.addEventListener('error', function(e) {
    if (e.target.tagName === 'IMG') {
        e.target.onerror = null;
        e.target.src = 'https://placehold.co/300x450/1a1a1a/666?text=No+Image';
    }
}, true);