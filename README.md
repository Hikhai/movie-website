# 🎬 MovieApp - Website Xem Phim Online

Website xem phim online miễn phí được xây dựng bằng Java Servlet/JSP, sử dụng API từ [KKPhim](https://phimapi.com). 

![Java](https://img.shields.io/badge/Java-17+-orange)
![Servlet](https://img.shields.io/badge/Jakarta%20Servlet-6.0-blue)
![Bootstrap](https://img. shields.io/badge/Bootstrap-5. 3-purple)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)

## 📸 Screenshots

### Trang chủ
- Hiển thị phim mới cập nhật
- Phim bộ, phim lẻ, hoạt hình
- Hero section với thống kê

### Trang chi tiết phim
- Thông tin phim đầy đủ
- Danh sách tập phim
- Chức năng yêu thích

### Trang xem phim
- Video player nhúng
- Chọn server (Vietsub/Thuyết minh)
- Danh sách tập bên cạnh

## 🚀 Tính năng

### 👤 Người dùng
- ✅ Đăng ký / Đăng nhập / Đăng xuất
- ✅ Xem danh sách phim (mới, bộ, lẻ, hoạt hình)
- ✅ Xem chi tiết phim
- ✅ Xem phim với nhiều server
- ✅ Tìm kiếm phim với autocomplete
- ✅ Lọc phim theo thể loại, quốc gia
- ✅ Thêm/xóa phim yêu thích
- ✅ Lịch sử xem phim

### 🔧 Kỹ thuật
- ✅ MVC Architecture
- ✅ RESTful API consumption
- ✅ Caching với MySQL
- ✅ Responsive Design
- ✅ AJAX/Fetch API
- ✅ Session Management

## 🛠️ Công nghệ sử dụng

### Backend
| Công nghệ | Phiên bản | Mô tả |
|-----------|-----------|-------|
| Java | 17+ | Ngôn ngữ chính |
| Jakarta Servlet | 6.0 | Xử lý HTTP request/response |
| JSP + JSTL | 3.0 | Template engine |
| MySQL | 8.0 | Cơ sở dữ liệu |
| Gson | 2.10+ | Parse JSON |
| BCrypt | 0.10+ | Mã hóa mật khẩu |

### Frontend
| Công nghệ | Phiên bản | Mô tả |
|-----------|-----------|-------|
| Bootstrap | 5.3 | CSS Framework |
| Bootstrap Icons | 1.11 | Icon library |
| Vanilla JavaScript | ES6+ | Client-side scripting |

### Server
| Công nghệ | Phiên bản | Mô tả |
|-----------|-----------|-------|
| Apache Tomcat | 10.1+ | Application Server |

## 📁 Cấu trúc thư mục

```
movie-website/
├── src/main/java/com/movieapp/
│   ├── model/                    # Data models (POJOs)
│   │   ├── User.java
│   │   ├── Movie.java
│   │   ├── MovieDetail.java
│   │   ├── Category.java
│   │   ├── Country.java
│   │   ├── Favorite.java
│   │   ├── WatchHistory.java
│   │   ├── ServerEpisode.java
│   │   └── EpisodeItem.java
│   │
│   ├── dao/                      # Data Access Objects
│   │   ├── UserDAO.java
│   │   ├── FavoriteDAO.java
│   │   ├── WatchHistoryDAO. java
│   │   ├── CacheDAO.java
│   │   └── DatabaseConnection.java
│   │
│   ├── service/                  # Business Logic
│   │   └── MovieApiService.java
│   │
│   ├── servlet/                  # Controllers
│   │   ├── HomeServlet.java
│   │   ├── MovieDetailServlet.java
│   │   ├── WatchServlet.java
│   │   ├── SearchServlet.java
│   │   ├── CategoryServlet.java
│   │   ├── CountryServlet.java
│   │   ├── TypeServlet.java
│   │   ├── LoginServlet.java
│   │   ├── RegisterServlet.java
│   │   ├── LogoutServlet.java
│   │   ├── FavoriteServlet. java
│   │   └── HistoryServlet.java
│   │
│   └── filter/                   # Filters
│       ├── AuthFilter.java
│       └── EncodingFilter.java
│
├── src/main/webapp/
│   ├── assets/
│   │   ├── css/
│   │   │   └── style. css
│   │   └── js/
│   │       └── main.js
│   │
│   ├── WEB-INF/
│   │   ├── views/
│   │   │   ├── includes/
│   │   │   │   ├── header. jsp
│   │   │   │   ├── footer. jsp
│   │   │   │   └── movie-card.jsp
│   │   │   ├── home.jsp
│   │   │   ├── movie-detail.jsp
│   │   │   ├── watch.jsp
│   │   │   ├── search.jsp
│   │   │   ├── category.jsp
│   │   │   ├── country. jsp
│   │   │   ├── type.jsp
│   │   │   ├── favorites.jsp
│   │   │   ├── history.jsp
│   │   │   ├── login.jsp
│   │   │   ├── register.jsp
│   │   │   └── error/
│   │   │       ├── 404. jsp
│   │   │       └── 500.jsp
│   │   └── web.xml
│   │
│   └── index.jsp
│
├── database/
│   └── movie_db.sql
│
├── pom.xml
└── README. md
```

## 🗄️ Cơ sở dữ liệu

### Sơ đồ ERD

```
┌─────────────┐     ┌─────────────────┐     ┌─────────────────┐
│   users     │     │   favorites     │     │  watch_history  │
├─────────────┤     ├─────────────────┤     ├─────────────────┤
│ id (PK)     │────<│ user_id (FK)    │     │ id (PK)         │
│ username    │     │ movie_slug      │     │ user_id (FK)    │
│ email       │     │ movie_name      │     │ movie_slug      │
│ password    │     │ movie_poster    │     │ movie_name      │
│ created_at  │     │ movie_year      │     │ movie_poster    │
└─────────────┘     │ created_at      │     │ episode_name    │
                    └─────────────────┘     │ episode_slug    │
                                            │ watched_at      │
       ┌─────────────────┐                  └─────────────────┘
       │   api_cache     │
       ├─────────────────┤
       │ id (PK)         │
       │ cache_key       │
       │ cache_data      │
       │ cache_type      │
       │ created_at      │
       │ expires_at      │
       └─────────────────┘
```

### Tạo Database

```sql
-- Tạo database
CREATE DATABASE movie_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE movie_db;

-- Bảng users
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Bảng favorites
CREATE TABLE favorites (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    movie_slug VARCHAR(255) NOT NULL,
    movie_name VARCHAR(255),
    movie_poster TEXT,
    movie_year INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY unique_favorite (user_id, movie_slug)
);

-- Bảng watch_history
CREATE TABLE watch_history (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    movie_slug VARCHAR(255) NOT NULL,
    movie_name VARCHAR(255),
    movie_poster TEXT,
    episode_name VARCHAR(100),
    episode_slug VARCHAR(255),
    watched_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Bảng api_cache
CREATE TABLE api_cache (
    id INT PRIMARY KEY AUTO_INCREMENT,
    cache_key VARCHAR(255) NOT NULL UNIQUE,
    cache_data LONGTEXT NOT NULL,
    cache_type VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP NOT NULL,
    INDEX idx_cache_key (cache_key),
    INDEX idx_expires_at (expires_at)
);
```

## ⚙️ Cài đặt

### Yêu cầu
- JDK 17 hoặc cao hơn
- Apache Tomcat 10.1+
- MySQL 8.0+
- Maven 3.6+
- IDE: Eclipse/IntelliJ IDEA

### Các bước cài đặt

1.  **Clone repository**
```bash
git clone https://github.com/your-username/movie-website.git
cd movie-website
```

2. **Tạo database**
```bash
mysql -u root -p < database/movie_db. sql
```

3. **Cấu hình database connection**

Mở file `src/main/java/com/movieapp/dao/DatabaseConnection.java` và sửa:
```java
private static final String URL = "jdbc:mysql://localhost:3306/movie_db";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_password";
```

4. **Build project với Maven**
```bash
mvn clean install
```

5.  **Deploy lên Tomcat**
- Copy file `target/movie-website. war` vào thư mục `webapps` của Tomcat
- Hoặc cấu hình trong IDE

6. **Truy cập website**
```
http://localhost:8080/movie-website/
```

## 🔌 API Reference

Website sử dụng API từ [KKPhim](https://phimapi.com):

| Endpoint | Mô tả |
|----------|-------|
| `GET /danh-sach/phim-moi-cap-nhat` | Phim mới cập nhật |
| `GET /v1/api/danh-sach/{type}` | Danh sách theo loại |
| `GET /v1/api/the-loai/{slug}` | Phim theo thể loại |
| `GET /v1/api/quoc-gia/{slug}` | Phim theo quốc gia |
| `GET /phim/{slug}` | Chi tiết phim |
| `GET /v1/api/tim-kiem` | Tìm kiếm phim |
| `GET /the-loai` | Danh sách thể loại |
| `GET /quoc-gia` | Danh sách quốc gia |

## 📝 License

MIT License - xem file [LICENSE](LICENSE) để biết thêm chi tiết.

## 👨‍💻 Tác giả

- **Tên**: [Your Name]
- **Email**: [your. email@example.com]
- **GitHub**: [github.com/your-username]

## 🙏 Acknowledgments

- [KKPhim API](https://phimapi.com) - Cung cấp dữ liệu phim
- [Bootstrap](https://getbootstrap.com) - CSS Framework
- [Bootstrap Icons](https://icons.getbootstrap. com) - Icon library