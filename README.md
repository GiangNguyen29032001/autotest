# SauceDemo Automation Testing Framework

## 1. Giới thiệu

Dự án kiểm thử tự động giao diện web [SauceDemo](https://www.saucedemo.com/) bằng Java, Selenium WebDriver và TestNG. Đây là bài tập cuối khóa Automation Testing, tập trung kiểm thử các chức năng chính của quy trình mua hàng trực tuyến.

## 2. Công nghệ sử dụng

| Công nghệ | Phiên bản / Mục đích |
|---|---|
| Java | JDK 21 |
| Selenium WebDriver | 4.35.0 |
| TestNG | 7.10.2 |
| Maven | Quản lý dependencies và thực thi test |
| IntelliJ IDEA | Môi trường phát triển |
| Google Chrome | Trình duyệt kiểm thử |
| Git / GitHub | Quản lý mã nguồn |

## 3. Kiến trúc framework

Framework áp dụng Page Object Model (POM), Module-Driven và Data-Driven Testing nhằm tăng khả năng tái sử dụng và bảo trì mã nguồn.

```text
SauceDemoAutomation/
├── src/
│   ├── main/java/
│   │   ├── actions/                 # Các luồng thao tác dùng chung
│   │   └── pages/                   # Page Objects và locator
│   └── test/java/
│       ├── data/                    # TestNG DataProvider
│       ├── tests/                   # Các lớp kiểm thử
│       └── untils/
│           └── Hook.java            # Setup và teardown
├── .gitignore
├── pom.xml
├── testng.xml
└── README.md
```

- **Pages:** Đóng gói locator và thao tác trên từng màn hình.
- **Actions:** Tái sử dụng các luồng Login, Cart và Checkout.
- **Data:** Cung cấp dữ liệu kiểm thử hợp lệ và không hợp lệ.
- **Tests:** Thực thi kịch bản và xác minh kết quả bằng Assert.
- **Hook:** Khởi tạo Chrome trước mỗi test và đóng trình duyệt sau khi test kết thúc.
- **Explicit Wait:** Hỗ trợ đồng bộ thao tác Selenium với giao diện.

## 4. Phạm vi kiểm thử

| Module | Nội dung kiểm thử | Số lượt dự kiến |
|---|---|---:|
| Login | Đăng nhập hợp lệ, không hợp lệ, truy cập trái phép, đăng xuất | 10 |
| Inventory | Danh sách sản phẩm, sắp xếp, chi tiết sản phẩm, thêm/xóa sản phẩm | 15 |
| Cart | Kiểm tra giỏ hàng, xóa sản phẩm và điều hướng | 10 |
| Checkout Information | Kiểm tra thông tin khách hàng và hủy thao tác | 6 |
| Checkout Overview | Kiểm tra thông tin đơn hàng, giá và điều hướng | 8 |
| Checkout Complete | Kiểm tra hoàn tất đơn hàng và quay về trang chủ sản phẩm | 5 |
| **Tổng** | | **54** |

Số lượt kiểm thử bao gồm các bộ dữ liệu được thực thi thông qua DataProvider. Test được phân nhóm Smoke và Regression.

## 5. Cài đặt và thực thi

### Yêu cầu môi trường

- JDK 21 và Apache Maven.
- Google Chrome, kết nối Internet.
- IntelliJ IDEA (khuyến nghị).
- Selenium Manager hỗ trợ quản lý ChromeDriver.

### Clone project

```bash
git clone https://github.com/GiangNguyen29032001/autotest.git
cd autotest
git checkout main
```

Mở thư mục chứa `pom.xml` bằng IntelliJ IDEA, chọn Project SDK là Java 21 và tải Maven dependencies.

### Chạy toàn bộ test bằng Maven

```bash
mvn clean test
```

### Chạy bằng IntelliJ IDEA

- Toàn bộ suite: chuột phải `testng.xml` → Run.
- Một class: mở class trong package `tests`, nhấn Run cạnh tên class.
- Một test method: nhấn Run cạnh tên method cần kiểm thử.

## 6. Báo cáo kiểm thử

Sau khi chạy bằng Maven, báo cáo được lưu tại `target/surefire-reports/`. Có thể xem số lượng test thực thi, PASS, FAIL, SKIP và stack trace của các test thất bại. Khi chạy trực tiếp bằng IntelliJ, xem kết quả trong cửa sổ Run.

## 7. Lưu ý

- Mỗi lượt test sử dụng một phiên Chrome riêng; suite được cấu hình chạy tuần tự.
- Kết quả thực tế phụ thuộc vào phiên bản website, trình duyệt và môi trường thực thi.
- Số lượng 54 là phạm vi kiểm thử dự kiến, không phải tuyên bố tất cả test đã PASS.
