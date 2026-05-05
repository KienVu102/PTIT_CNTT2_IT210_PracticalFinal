# Hướng dẫn chạy hệ thống "Ví Căn Tin"

## Bước 1: Chuẩn bị Database MySQL

### 1.1. Khởi động MySQL Server
- Mở XAMPP/WAMP/MAMP hoặc MySQL Server
- Đảm bảo MySQL service đang chạy (port 3306)

### 1.2. Tạo Database
Chạy file SQL bằng một trong các cách:

**Cách 1: Dùng command line**
```bash
mysql -u root -p
# Nhập mật khẩu: cocailon$10206
mysql> source D:\Java Web\PracticalFinal\src\canteen_db.sql;
```

**Cách 2: Dùng MySQL Workbench/phpMyAdmin**
- Mở MySQL Workbench
- Kết nối với server (localhost, root, cocailon$10206)
- Copy và paste nội dung file canteen_db.sql
- Execute (chạy) script

### 1.3. Kiểm tra Database
```sql
USE canteen_db;
SHOW TABLES;
SELECT * FROM wallet;
SELECT * FROM transaction_history;
```

## Bước 2: Chạy ứng dụng Spring Boot

### 2.1. Kiểm tra cấu hình
File `application.properties` đã có:
- Database URL: jdbc:mysql://localhost:3306/canteen_db
- Username: root
- Password: cocailon$10206

### 2.2. Chạy ứng dụng
**Cách 1: Dùng IntelliJ IDEA**
- Click chuột phải vào file `PracticalFinalApplication.java`
- Chọn "Run 'PracticalFinalApplication()'"

**Cách 2: Dùng Maven**
```bash
cd "D:\Java Web\PracticalFinal"
mvn spring-boot:run
```

**Cách 3: Dùng JAR file**
```bash
mvn clean package
java -jar target/PracticalFinal-0.0.1-SNAPSHOT.jar
```

### 2.3. Kiểm tra ứng dụng
- Mở browser: http://localhost:8080
- Kiểm tra console để thấy SQL statements (nếu show-sql=true)

## Bước 3: Test hệ thống

### 3.1. Test bằng Postman/cURL
```bash
# Test chuyển tiền
curl -X POST http://localhost:8080/api/wallet/transfer \
  -H "Content-Type: application/json" \
  -d '{"fromWalletId": 1, "toWalletId": 2, "amount": 100000}'

# Test lấy lịch sử giao dịch
curl http://localhost:8080/api/transactions/wallet/1

# Test lọc giao dịch lớn
curl http://localhost:8080/api/transactions/amount-greater?minAmount=50000
```

### 3.2. Test bằng JUnit
Chạy file test trong src/test/java/

## Lỗi thường gặp và cách fix

### 1. Connection refused
- Kiểm tra MySQL server đã chạy chưa
- Kiểm tra port 3306 có bị chiếm không

### 2. Access denied
- Kiểm tra username/password trong application.properties
- Đảm bảo user root có quyền truy cập canteen_db

### 3. Table doesn't exist
- Chạy lại file canteen_db.sql
- Kiểm tra ddl-auto=update trong application.properties

### 4. Port 8080 đang bị chiếm
- Thay đổi port trong application.properties:
  ```
  server.port=8081
  ```

## Xóa dữ liệu và chạy lại
```sql
DROP DATABASE IF EXISTS canteen_db;
-- Sau đó chạy lại file canteen_db.sql
```
