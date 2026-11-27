# SauceDemo Automation - Java Selenium TestNG

Bài cuối khóa kiểm thử tự động trang https://www.saucedemo.com/.

## Công nghệ
- Java 21, Maven, Selenium 4.35.0, TestNG 7.10.2
- Page Object Model (`pages`), Module-Driven (`actions`), Data-Driven (`data`), Hook (`untils`)

## Yêu cầu
- JDK 21, Maven, Google Chrome và kết nối Internet.
- Selenium Manager sẽ cố gắng tự quản lý ChromeDriver phù hợp.

## Chạy
1. Giải nén, mở thư mục `SauceDemoAutomation` bằng IntelliJ IDEA.
2. Chọn **Load Maven Changes** và kiểm tra Project SDK = Java 21.
3. Chạy `mvn clean test` trong Terminal, hoặc chuột phải `testng.xml` > Run.
4. Xem báo cáo trong `target/surefire-reports/`.

## Bộ test
- Login: 10 lượt chạy (1 valid, 7 invalid, 1 unauthorized, 1 logout)
- Inventory: 15 tests
- Cart: 10 tests
- Checkout Information: 6 lượt chạy (5 DataProvider, 1 cancel)
- Checkout Overview: 8 tests
- Checkout Complete: 5 tests
- **Tổng: 54 lượt kiểm thử dự kiến** (DataProvider được tính theo số dòng dữ liệu).

## GitHub
```bash
git init
git add .
git commit -m "Build SauceDemo Selenium TestNG automation framework"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/SauceDemoAutomation.git
git push -u origin main
```
Tạo repository rỗng trên GitHub trước khi chạy `git remote add origin` và thay `YOUR_USERNAME`.

## Lưu ý
- Không phải mọi test đều đã được chạy thực tế trong môi trường này. Hãy chạy và điều chỉnh locator/expected theo phiên bản SauceDemo tại thời điểm nộp bài.
- Mỗi test tạo một phiên Chrome riêng; không chạy song song trong bản mẫu này.
- Test case sort kiểm tra thứ tự, không phải tìm kiếm theo từ khóa.
