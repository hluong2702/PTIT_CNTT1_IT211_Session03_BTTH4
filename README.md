# Spring Boot Web Service - SinhVien API

## 📌 Mô tả dự án
Đây là một Web Service đơn giản xây dựng bằng **Spring Boot** có khả năng trả về danh sách sinh viên dưới dạng **JSON** hoặc **XML** tùy theo header `Accept` của client.

## 🎯 Yêu cầu đã hoàn thành

✅ Tạo project Spring Boot với dependencies: Spring Web, jackson-dataformat-xml  
✅ Tạo class SinhVien với thuộc tính: maSV, hoTen, diemTB  
✅ Tạo @RestController với endpoint GET /sinhvien  
✅ Hỗ trợ cả JSON và XML format  
✅ Chạy trên port 8080  
✅ Kiểm tra thành công với cả 3 trường hợp Accept header  

## 🚀 Cách sử dụng

### 1. Khởi động ứng dụng
```bash
./gradlew bootRun
```

### 2. Test endpoint

#### JSON Response:
```bash
curl -X GET http://localhost:8080/sinhvien -H "Accept: application/json"
```

#### XML Response:
```bash
curl -X GET http://localhost:8080/sinhvien -H "Accept: application/xml"
```

#### Default (*/★):
```bash
curl -X GET http://localhost:8080/sinhvien
```

## 📊 Postman Testing

Dữ liệu test (5 sinh viên):
- SV001 - Nguyễn Văn A - 8.5
- SV002 - Trần Thị B - 9.0
- SV003 - Lê Hoàng C - 7.8
- SV004 - Phạm Minh D - 8.2
- SV005 - Đỗ Thế E - 9.5

## 📁 Cấu trúc project

```
PTIT_CNTT1_IT211_Session03_BTTH4/
├── src/main/java/org/example/ptit_cntt1_it211_session03_btth4/
│   ├── PtitCntt1It211Session03Btth4Application.java (Main Application)
│   ├── model/
│   │   └── SinhVien.java (Entity class)
│   └── controller/
│       └── SinhVienController.java (REST Controller)
├── src/main/resources/
│   └── application.properties (server.port=8080)
├── build.gradle (Dependencies)
└── GUIDE.md (Hướng dẫn chi tiết)
```

## 🔧 Dependencies

- **spring-boot-starter-web**: Spring Web framework
- **jackson-dataformat-xml**: XML serialization support
- **lombok**: Getter/Setter auto-generation
- **spring-boot-devtools**: Hot reload

## ✨ Tính năng chính

1. **Content Negotiation**: Tự động chuyển đổi JSON/XML dựa trên Accept header
2. **RESTful API**: Endpoint GET đơn giản và rõ ràng
3. **Sample Data**: 5 sinh viên với dữ liệu tiếng Việt
4. **Hot Reload**: DevTools hỗ trợ reload tự động khi code thay đổi

---
**Version**: 1.0  
**Created**: May 17, 2026  
**Status**: ✅ Ready for submission

