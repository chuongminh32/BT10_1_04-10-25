# Spring Boot + Spring Security Demo

Demo project hướng dẫn cấu hình Spring Security (theo slide).

---

## ⚙️ Cấu hình User
Trong class `SecurityConfig.java` đã cấu hình sẵn 2 user cố định:

- **Admin**  
  - Username: `chuong`  
  - Password: `123`  
  - Role: `ROLE_ADMIN`

- **User**  
  - Username: `user`  
  - Password: `123`  
  - Role: `ROLE_USER`

---

## 🚀 Cách chạy project

1. Import project vào **IntelliJ IDEA** hoặc **Spring Tool Suite (STS)**.
2. Chạy ứng dụng Spring Boot (`SecurityDemoApplication.java`).
3. Mở trình duyệt và truy cập:  
   👉 [http://localhost:8080/login](http://localhost:8080/login)

---

## 🔑 Đăng nhập & Test API

### 1. Truy cập trang login
- Spring Security sẽ hiển thị form login mặc định.

### 2. Đăng nhập
- Dùng tài khoản `chuong/123` (ROLE_ADMIN) hoặc `user/123` (ROLE_USER).

### 3. Các URL test

#### ✅ URL public (không cần login)
- **http://localhost:8080/hello**  
  Kết quả:  
  ```text
  hello is Guest
