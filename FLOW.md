# 🔄 Luồng Code - MovieApp

Tài liệu mô tả chi tiết luồng hoạt động của ứng dụng MovieApp.

## 📊 Kiến trúc tổng quan

```
┌─────────────────────────────────────────────────────────────────┐
│                         CLIENT (Browser)                         │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────────┐  │
│  │    HTML     │  │     CSS     │  │      JavaScript         │  │
│  │    (JSP)    │  │  (style.css)│  │       (main.js)         │  │
│  └─────────────┘  └─────────────┘  └─────────────────────────┘  │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼ HTTP Request
┌─────────────────────────────────────────────────────────────────┐
│                         FILTERS                                  │
│  ┌─────────────────────┐  ┌─────────────────────────────────┐   │
│  │   EncodingFilter    │  │         AuthFilter              │   │
│  │   (UTF-8 encoding)  │  │   (Authentication check)        │   │
│  └─────────────────────┘  └─────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                       SERVLETS (Controllers)                     │
│  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌──────────┐           │
│  │  Home    │ │  Movie   │ │  Watch   │ │  Search  │           │
│  │ Servlet  │ │ Detail   │ │ Servlet  │ │ Servlet  │           │
│  └──────────┘ └──────────┘ └──────────┘ └──────────┘           │
│  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌──────────┐           │
│  │ Category │ │ Country  │ │  Login   │ │ Register │           │
│  │ Servlet  │ │ Servlet  │ │ Servlet  │ │ Servlet  │           │
│  └──────────┘ └──────────┘ └──────────┘ └──────────┘           │
│  ┌──────────┐ ┌──────────┐ ┌──────────┐                        │
│  │ Favorite │ │ History  │ │  Type    │                        │
│  │ Servlet  │ │ Servlet  │ │ Servlet  │                        │
│  └──────────┘ └──────────┘ └──────────┘                        │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                       SERVICES                                   │
│  ┌─────────────────────────────────────────────────────────┐    │
│  │                   MovieApiService                        │    │
│  │  - getLatestMovies()    - getMoviesByCategory()         │    │
│  │  - getMovieDetail()     - getMoviesByCountry()          │    │
│  │  - searchMovies()       - getCategoryList()             │    │
│  │  - getMoviesByType()    - getCountryList()              │    │
│  └─────────────────────────────────────────────────────────┘    │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                          DAOs                                    │
│  ┌────────────┐ ┌────────────┐ ┌──────────────┐ ┌───────────┐  │
│  │  UserDAO   │ │ FavoriteDAO│ │WatchHistory  │ │ CacheDAO  │  │
│  │            │ │            │ │    DAO       │ │           │  │
│  └────────────┘ └────────────┘ └──────────────┘ └───────────┘  │
│                          │                                       │
│                          ▼                                       │
│  ┌─────────────────────────────────────────────────────────┐    │
│  │              DatabaseConnection (Singleton)              │    │
│  └─────────────────────────────────────────────────────────┘    │
└─────────────────────────────────────────────────────────────────┘
                              │
              ┌───────────────┴───────────────┐
              ▼                               ▼
┌─────────────────────────┐     ┌─────────────────────────┐
│      MySQL Database     │     │     External API        │
│  ┌───────────────────┐  │     │   (phimapi.com)         │
│  │ users             │  │     │  ┌───────────────────┐  │
│  │ favorites         │  │     │  │ /phim/{slug}      │  │
│  │ watch_history     │  │     │  │ /v1/api/tim-kiem  │  │
│  │ api_cache         │  │     │  │ /the-loai         │  │
│  └───────────────────┘  │     │  │ /quoc-gia         │  │
└─────────────────────────┘     │  └───────────────────┘  │
                                └─────────────────────────┘
```

---

## 🔄 Luồng chi tiết từng chức năng

### 1. 🏠 Xem trang chủ

```
┌──────────┐    ┌─────────────┐    ┌─────────────────┐    ┌──────────┐
│  Client  │───>│ HomeServlet │───>│ MovieApiService │───>│   API    │
└──────────┘    └─────────────┘    └─────────────────┘    └──────────┘
     │                │                     │                   │
     │   GET /home    │                     │                   │
     │ ──────────────>│                     │                   │
     │                │  getLatestMovies()  │                   │
     │                │ ───────────────────>│                   │
     │                │                     │  Check Cache      │
     │                │                     │ ────────────────> │
     │                │                     │  <─── Cache Miss  │
     │                │                     │                   │
     │                │                     │  HTTP GET         │
     │                │                     │ ────────────────> │
     │                │                     │  <─── JSON Data   │
     │                │                     │                   │
     │                │                     │  Save to Cache    │
     │                │  <── List<Movie> ───│                   │
     │                │                     │                   │
     │                │  getMoviesByType()  │                   │
     │                │ ───────────────────>│  (repeat...)      │
     │                │                     │                   │
     │                │  getCategoryList()  │                   │
     │                │ ───────────────────>│                   │
     │                │                     │                   │
     │                │  Forward to JSP     │                   │
     │  <─────────────│  (home.jsp)         │                   │
     │   HTML Response│                     │                   │
```

**Code Flow:**
```
1. Client request: GET /home
2. EncodingFilter: Set UTF-8 encoding
3. HomeServlet. doGet():
   a. movieApiService.getLatestMovies(1) → Lấy phim mới
   b. movieApiService.getMoviesByType("phim-bo", 1) → Lấy phim bộ
   c. movieApiService. getMoviesByType("phim-le", 1) → Lấy phim lẻ
   d. movieApiService.getMoviesByType("hoat-hinh", 1) → Lấy hoạt hình
   e. movieApiService.getCategoryList() → Lấy danh sách thể loại
   f.  movieApiService.getCountryList() → Lấy danh sách quốc gia
   g. request.setAttribute() → Đặt data vào request
   h. forward("/WEB-INF/views/home.jsp") → Render JSP
4. home.jsp: Render HTML với JSTL
5. Response: HTML page
```

---

### 2.  🎬 Xem chi tiết phim

```
┌──────────┐    ┌───────────────────┐    ┌─────────────────┐    ┌──────────┐
│  Client  │───>│ MovieDetailServlet│───>│ MovieApiService │───>│   API    │
└──────────┘    └───────────────────┘    └─────────────────┘    └──────────┘
     │                    │                      │                    │
     │  GET /phim/slug    │                      │                    │
     │ ──────────────────>│                      │                    │
     │                    │ getMovieDetailParsed │                    │
     │                    │ ─────────────────────>                    │
     │                    │                      │  GET /phim/slug    │
     │                    │                      │ ──────────────────>│
     │                    │                      │  <── JSON ─────────│
     │                    │  <── MovieDetail ────│                    │
     │                    │                      │                    │
     │                    │  Check user session  │                    │
     │                    │  FavoriteDAO. isFav() │                    │
     │                    │                      │                    │
     │                    │  Forward to JSP      │                    │
     │  <─────────────────│  (movie-detail.jsp)  │                    │
```

**Code Flow:**
```
1.  Client request: GET /phim/vo-boc-2025
2. MovieDetailServlet.doGet():
   a.  Extract slug từ pathInfo: "vo-boc-2025"
   b. movieApiService.getMovieDetailParsed(slug):
      - getMovieDetail(slug) → Gọi API hoặc lấy từ cache
      - Parse JSON → MovieDetail object
      - Parse categories, countries, actors, directors
      - Parse episodes (ServerEpisode, EpisodeItem)
   c. Check session → Nếu có user:
      - favoriteDAO.isFavorite(userId, slug)
   d. setAttribute("movie", movieDetail)
   e. setAttribute("isFavorite", true/false)
   f. forward("/WEB-INF/views/movie-detail. jsp")
3.  movie-detail.jsp: Render thông tin phim, danh sách tập
```

---

### 3. 📺 Xem phim

```
┌──────────┐    ┌──────────────┐    ┌─────────────────┐
│  Client  │───>│ WatchServlet │───>│ MovieApiService │
└──────────┘    └──────────────┘    └─────────────────┘
     │                 │                     │
     │  GET /xem-phim/ │                     │
     │  slug? server=0  │                     │
     │  &tap=tap-01    │                     │
     │ ───────────────>│                     │
     │                 │ getMovieDetailParsed│
     │                 │ ───────────────────>│
     │                 │  <── MovieDetail ───│
     │                 │                     │
     │                 │  Parse server index │
     │                 │  Find episode URL   │
     │                 │                     │
     │                 │  Save watch history │
     │                 │  (if logged in)     │
     │                 │                     │
     │                 │  Forward to JSP     │
     │  <──────────────│  (watch.jsp)        │
```

**Code Flow:**
```
1.  Client request: GET /xem-phim/vo-boc-2025? server=0&tap=tap-01
2. WatchServlet.doGet():
   a.  Extract slug: "vo-boc-2025"
   b. Get params: server="0", tap="tap-01"
   c. movieApiService.getMovieDetailParsed(slug)
   d.  Tìm video URL từ episodes[serverIndex]. episodes[tapSlug]
   e.  Nếu user đã login:
      - watchHistoryDAO.addHistory(userId, slug, name, poster, epName, epSlug)
   f. setAttribute("movie", movieDetail)
   g.  setAttribute("currentEpisode", tapSlug)
   h. forward("/WEB-INF/views/watch.jsp")
3. watch.jsp:
   - Render video player với iframe src = linkEmbed
   - Render danh sách tập với active state
   - Render server selection buttons
```

---

### 4. 🔍 Tìm kiếm phim

```
┌──────────┐    ┌───────────────┐    ┌─────────────────┐
│  Client  │───>│ SearchServlet │───>│ MovieApiService │
└──────────┘    └───────────────┘    └─────────────────┘
     │                  │                     │
     │  [Autocomplete]  │                     │
     │  GET /api/search │                     │
     │  ?keyword=abc    │                     │
     │ ────────────────>│                     │
     │                  │  searchMovies()     │
     │                  │ ───────────────────>│
     │                  │  <── List<Movie> ───│
     │  <── JSON ───────│                     │
     │                  │                     │
     │  [Full Search]   │                     │
     │  GET /tim-kiem   │                     │
     │  ?keyword=abc    │                     │
     │ ────────────────>│                     │
     │                  │  searchMovies()     │
     │                  │ ───────────────────>│
     │                  │  <── List<Movie> ───│
     │                  │  Forward to JSP     │
     │  <── HTML ───────│  (search.jsp)       │
```

**Code Flow:**
```
1.  Autocomplete (AJAX):
   a. User gõ >= 2 ký tự → main.js debounce 300ms
   b. fetch("/api/search?keyword=...")
   c. SearchServlet.handleApiSearch():
      - movieApiService.searchMovies(keyword, 1)
      - Lấy tối đa 8 kết quả
      - response.getWriter().print(gson.toJson(movies))
   d. main.js render dropdown suggestions

2. Full Search (Page):
   a. User submit form hoặc click "Xem tất cả"
   b. GET /tim-kiem?keyword=... &page=1
   c. SearchServlet.handlePageSearch():
      - movieApiService.searchMovies(keyword, page)
      - Parse pagination info
      - setAttribute("movies", movies)
      - setAttribute("totalPages", totalPages)
      - forward("/WEB-INF/views/search. jsp")
```

---

### 5. ❤️ Thêm/Xóa yêu thích

```
┌──────────┐    ┌─────────────────┐    ┌─────────────┐    ┌──────────┐
│  Client  │───>│ FavoriteServlet │───>│ FavoriteDAO │───>│  MySQL   │
└──────────┘    └─────────────────┘    └─────────────┘    └──────────┘
     │                   │                    │                │
     │  POST /favorites  │                    │                │
     │  action=add       │                    │                │
     │  slug=...          │                    │                │
     │ ─────────────────>│                    │                │
     │                   │  Check session     │                │
     │                   │  Get user          │                │
     │                   │                    │                │
     │                   │  addFavorite()     │                │
     │                   │ ──────────────────>│                │
     │                   │                    │  INSERT INTO   │
     │                   │                    │ ──────────────>│
     │                   │                    │  <── Success ──│
     │                   │  <── true/false ───│                │
     │                   │                    │                │
     │  <── JSON ────────│ {"success": true}  │                │
```

**Code Flow:**
```
1.  Client click nút "Yêu thích"
2. main.js:
   a. preventDefault()
   b.  Lấy data từ button: slug, name, poster, year, isFavorite
   c.  Xác định action: isFavorite ?  "remove" : "add"
   d. fetch POST /favorites với FormData
3. FavoriteServlet.doPost():
   a. Check session → Lấy user
   b.  Nếu không có user → return {"success": false, "message": "Vui lòng đăng nhập"}
   c.  Lấy parameters: action, slug, name, poster, year
   d.  Nếu action="add":
      - favoriteDAO.addFavorite(userId, slug, name, poster, year)
   e.  Nếu action="remove":
      - favoriteDAO.removeFavorite(userId, slug)
   f. Return JSON response
4. main.js:
   a. Parse JSON response
   b. Update button UI (icon, text, class)
   c.  Show toast notification
```

---

### 6. 🔐 Đăng nhập

```
┌──────────┐    ┌──────────────┐    ┌─────────┐    ┌──────────┐
│  Client  │───>│ LoginServlet │───>│ UserDAO │───>│  MySQL   │
└──────────┘    └──────────────┘    └─────────┘    └──────────┘
     │                 │                 │              │
     │  GET /login     │                 │              │
     │ ───────────────>│                 │              │
     │  <── login. jsp ─│                 │              │
     │                 │                 │              │
     │  POST /login    │                 │              │
     │  username=...   │                 │              │
     │  password=...   │                 │              │
     │ ───────────────>│                 │              │
     │                 │  findByUsername │              │
     │                 │ ───────────────>│              │
     │                 │                 │  SELECT      │
     │                 │                 │ ────────────>│
     │                 │                 │  <── User ───│
     │                 │  <── User ──────│              │
     │                 │                 │              │
     │                 │  BCrypt. check() │              │
     │                 │  session.set()  │              │
     │                 │                 │              │
     │  <── Redirect ──│  /home          │              │
```

**Code Flow:**
```
1.  GET /login:
   a. LoginServlet.doGet()
   b. Check session → Nếu đã login → redirect /home
   c.  forward("/WEB-INF/views/login.jsp")

2. POST /login:
   a. LoginServlet.doPost()
   b.  Lấy username, password từ request
   c. userDAO.findByUsername(username):
      - SELECT * FROM users WHERE username = ? 
      - Return User object hoặc null
   d.  Nếu user == null → Error "Tài khoản không tồn tại"
   e.  BCrypt.checkpw(password, user.getPassword()):
      - Nếu false → Error "Mật khẩu không đúng"
   f. session.setAttribute("user", user)
   g. Check redirect parameter → redirect hoặc /home
```

---

### 7. 📝 Đăng ký

```
┌──────────┐    ┌─────────────────┐    ┌─────────┐    ┌──────────┐
│  Client  │───>│ RegisterServlet │───>│ UserDAO │───>│  MySQL   │
└──────────┘    └─────────────────┘    └─────────┘    └──────────┘
     │                   │                  │              │
     │  POST /register   │                  │              │
     │  username=...     │                  │              │
     │  email=...         │                  │              │
     │  password=...     │                  │              │
     │ ─────────────────>│                  │              │
     │                   │  Validate input  │              │
     │                   │                  │              │
     │                   │  Check exists    │              │
     │                   │ ────────────────>│              │
     │                   │  <── null ───────│ (not exists) │
     │                   │                  │              │
     │                   │  BCrypt.hash()   │              │
     │                   │                  │              │
     │                   │  register()      │              │
     │                   │ ────────────────>│              │
     │                   │                  │  INSERT      │
     │                   │                  │ ────────────>│
     │                   │  <── success ────│              │
     │                   │                  │              │
     │  <── Redirect ────│  /login          │              │
```

---

## 🗃️ Cache Flow

```
┌─────────────────┐    ┌───────────┐    ┌──────────┐    ┌──────────┐
│ MovieApiService │───>│ CacheDAO  │───>│  MySQL   │    │ Ext.  API │
└─────────────────┘    └───────────┘    └──────────┘    └──────────┘
        │                   │                │               │
        │  getCache(key)    │                │               │
        │ ─────────────────>│                │               │
        │                   │  SELECT WHERE  │               │
        │                   │  expires_at >  │               │
        │                   │  NOW()         │               │
        │                   │ ──────────────>│               │
        │                   │                │               │
        │ [Cache HIT]       │  <── data ─────│               │
        │ <── JSON data ────│                │               │
        │                   │                │               │
        │ [Cache MISS]      │  <── null ─────│               │
        │                   │                │               │
        │  HTTP GET         │                │               │
        │ ──────────────────│────────────────│──────────────>│
        │  <── JSON ────────│────────────────│───────────────│
        │                   │                │               │
        │  setCache(key,    │                │               │
        │    data, ttl)     │                │               │
        │ ─────────────────>│                │               │
        │                   │  INSERT/UPDATE │               │
        │                   │ ──────────────>│               │
```

**Cache TTL:**
- Phim mới cập nhật: 30 phút
- Chi tiết phim: 60 phút
- Danh sách thể loại/quốc gia: 24 giờ
- Kết quả tìm kiếm: 30 phút

---

## 🔒 Filter Chain

```
┌──────────────────────────────────────────────────────────┐
│                     Request Flow                          │
└──────────────────────────────────────────────────────────┘
                           │
                           ▼
              ┌─────────────────────────┐
              │     EncodingFilter      │
              │  ───────────────────    │
              │  request.setCharacter   │
              │  Encoding("UTF-8")      │
              │  response.setCharacter  │
              │  Encoding("UTF-8")      │
              └─────────────────────────┘
                           │
                           ▼
              ┌─────────────────────────┐
              │       AuthFilter        │
              │  ───────────────────    │
              │  Check protected URLs:  │
              │  - /favorites           │
              │  - /history             │
              │  - /profile             │
              │                         │
              │  If not logged in:      │
              │  → Redirect to /login   │
              └─────────────────────────┘
                           │
                           ▼
              ┌─────────────────────────┐
              │        Servlet          │
              │   (Target endpoint)     │
              └─────────────────────────┘
```

---

## 📱 Frontend JavaScript Flow

### Search Autocomplete

```javascript
User types → debounce(300ms) → fetch API → render dropdown

┌────────────┐   ┌──────────────┐   ┌─────────────┐   ┌────────────┐
│ Input Event│──>│ Debounce     │──>│ Fetch API   │──>│ Render     │
│            │   │ Timer 300ms  │   │ /api/search │   │ Suggestions│
└────────────┘   └──────────────┘   └─────────────┘   └────────────┘
```

### Favorite Toggle

```javascript
Click → Disable btn → Fetch POST → Update UI → Enable btn

┌─────────┐   ┌──────────┐   ┌─────────────┐   ┌──────────┐
│  Click  │──>│ Disable  │──>│ POST        │──>│ Update   │
│  Event  │   │ Button   │   │ /favorites  │   │ Button   │
└─────────┘   └──────────┘   └─────────────┘   └──────────┘
                                    │
                                    ▼
                            ┌─────────────┐
                            │ Show Toast  │
                            │ Notification│
                            └─────────────┘
```

---

## 📊 Request/Response Examples

### 1. API Search Response

```json
// GET /api/search? keyword=võ

[
  {
    "id": "123",
    "name": "Võ Bọc",
    "slug": "vo-boc-2025",
    "originName": "The Masked",
    "posterUrl": "https://phimimg.com/upload/.. .",
    "year": 2025,
    "episodeCurrent": "Hoàn Tất (10/10)",
    "quality": "HD"
  },
  ... 
]
```

### 2.  Favorite Toggle Response

```json
// POST /favorites
// Body: action=add&slug=vo-boc-2025&name=Võ Bọc&... 

{
  "success": true,
  "message": "Đã thêm vào yêu thích"
}
```

### 3. Movie Detail API Response

```json
// GET https://phimapi. com/phim/vo-boc-2025

{
  "status": true,
  "movie": {
    "name": "Võ Bọc",
    "slug": "vo-boc-2025",
    "origin_name": "The Masked",
    "content": "Nội dung phim.. .",
    "category": [... ],
    "country": [...],
    "actor": [...],
    "director": [...]
  },
  "episodes": [
    {
      "server_name": "Vietsub #1",
      "server_data": [
        {
          "name": "Tập 1",
          "slug": "tap-1",
          "link_embed": "https://..."
        }
      ]
    }
  ]
}
```

---

## 🔧 Troubleshooting

### Common Issues

| Vấn đề | Nguyên nhân | Giải pháp |
|--------|-------------|-----------|
| 404 Not Found | Servlet không được đăng ký | Kiểm tra @WebServlet annotation |
| CSS không load | Cache browser | Ctrl+Shift+R hoặc thêm ? v=2 |
| Database error | Sai connection string | Kiểm tra DatabaseConnection. java |
| Session null | Cookie bị xóa | Kiểm tra session timeout |
| API timeout | Mạng chậm | Tăng timeout trong MovieApiService |

---

*Tài liệu được tạo cho MovieApp v1.0*