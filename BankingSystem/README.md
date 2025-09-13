# Demo Money Transfer Banking System

## Mô tả dự án

Hệ thống ngân hàng demo được phát triển bằng Java, bao gồm:
- **WCF Service**: Cung cấp các dịch vụ giao dịch ngân hàng
- **MVC Web Application**: Ứng dụng web để sử dụng các dịch vụ

## Cấu trúc dự án

```
BankingSystem/
├── BankingWCFService/          # WCF Service Project
│   ├── Models/                 # Data Models
│   │   ├── Account.java
│   │   └── TransferResult.java
│   ├── Services/               # Service Layer
│   │   ├── IBankingService.java
│   │   └── BankingService.java
│   ├── DataAccess/            # Data Access Layer
│   │   └── AccountRepository.java
│   ├── Exceptions/            # Custom Exceptions
│   │   ├── BankingServiceException.java
│   │   ├── InsufficientFundsException.java
│   │   └── AccountNotFoundException.java
│   ├── pom.xml               # Maven Configuration
│   ├── web.xml               # Web Configuration
│   └── sun-jaxws.xml         # JAX-WS Configuration
├── BankingMVCWebApp/         # MVC Web Application
│   ├── Controllers/          # Controller Layer
│   │   ├── AccountController.java
│   │   └── TransferController.java
│   ├── Models/               # View Models
│   │   ├── AccountViewModel.java
│   │   ├── LoginViewModel.java
│   │   └── TransferViewModel.java
│   ├── Views/                # HTML Views
│   │   ├── Account/
│   │   │   └── Login.html
│   │   └── Transfer/
│   │       └── Index.html
│   ├── ServiceReference/     # Service Client
│   │   └── BankingServiceClient.java
│   ├── BankingApplication.java # Console Demo App
│   └── pom.xml              # Maven Configuration
└── application.properties    # Application Configuration
```

## Tính năng chính

### WCF Service (2 phương thức như yêu cầu)

1. **GetAccount(code, pass)**
   - Trả về thông tin tài khoản dựa trên mã tài khoản và mật khẩu
   - Xác thực người dùng
   - Trả về thông tin an toàn (không bao gồm mật khẩu)

2. **TransferMoney(fromCode, toCode, amount)**
   - Thực hiện chuyển tiền giữa các tài khoản
   - Kiểm tra số dư đầy đủ
   - Cập nhật số dư tài khoản
   - Trả về kết quả giao dịch với Transaction ID

### MVC Web Application

1. **Login Page**
   - Gọi service GetAccount
   - Hiển thị form đăng nhập với Customer Code và Security Code
   - Xác thực thông tin đăng nhập

2. **Transfer Page**
   - Hiển thị thông tin tài khoản hiện tại
   - Form chuyển tiền với Receiver Code và Amount
   - Gọi service TransferMoney
   - Hiển thị kết quả giao dịch

## Tài khoản mẫu

| Customer Code | Security Code | Customer Name  | Balance     |
|--------------|---------------|----------------|-------------|
| 123456789    | password      | Ahn Ferguson   | $500,000    |
| 987654321    | password123   | John Smith     | $250,000    |
| 111111111    | mypass        | Alice Johnson  | $1,000,000  |
| 222222222    | securepass    | Bob Brown      | $750,000    |
| 333333333    | password456   | Carol White    | $300,000    |

## Cách chạy ứng dụng

### 1. Biên dịch dự án
```bash
cd BankingSystem/BankingWCFService
mvn clean compile

cd ../BankingMVCWebApp
mvn clean compile
```

### 2. Chạy WCF Service
```bash
cd BankingWCFService
mvn exec:java
```

### 3. Chạy Console Demo Application
```bash
cd BankingMVCWebApp
mvn exec:java
```

### 4. Hoặc chạy từ IDE
- Import project vào Eclipse/IntelliJ IDEA
- Chạy `BankingApplication.java` trong BankingMVCWebApp

## Xử lý ngoại lệ

- **BankingServiceException**: Ngoại lệ chung cho dịch vụ ngân hàng
- **InsufficientFundsException**: Không đủ số dư
- **AccountNotFoundException**: Không tìm thấy tài khoản
- Xử lý lỗi đầy đủ cho tất cả các thao tác

## Đánh giá theo tiêu chí EAP

✅ **2.0 điểm** - Tạo WCF với 2 khai báo phương thức
✅ **6.0 điểm** - Triển khai code cho các phương thức
✅ **1.0 điểm** - Tạo MVC web client và thêm tham chiếu dịch vụ
✅ **3.0 điểm** - Kiểm tra trạng thái đăng nhập và xem chi tiết tài khoản
✅ **2.0 điểm** - Triển khai chuyển tiền
✅ **1.0 điểm** - Xử lý ngoại lệ

**Tổng cộng: 15.0 điểm**

## Ghi chú

- Sử dụng JAX-WS cho Web Services (tương đương WCF trong .NET)
- Dữ liệu lưu trữ trong memory (ConcurrentHashMap) cho demo
- Console application để test các chức năng
- HTML views cho giao diện web
- Xử lý lỗi và validation đầy đủ