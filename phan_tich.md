# Phần 1 - Phân tích: So sánh HQL và Native Query

## 1. Native Query (Truy vấn SQL gốc)
- **Đặc điểm:** Sử dụng cú pháp SQL trực tiếp (ví dụ: `SELECT * FROM medicines WHERE expiry_date < ?`). 
- **Ưu điểm:** Dễ hiểu với những ai đã quen thuộc với SQL, tận dụng được tính năng và hàm độc quyền của từng hệ quản trị cơ sở dữ liệu (MySQL, PostgreSQL, Oracle,...).
- **Nhược điểm:** Phụ thuộc vào loại cơ sở dữ liệu (Database-dependent) và cấu trúc bảng thực tế. Nếu bạn thay đổi tên cột hoặc tên bảng trong cơ sở dữ liệu, ứng dụng sẽ lỗi toàn loạt vì mã Java không biết được sự thay đổi đó.

## 2. HQL (Hibernate Query Language) / JPQL (Java Persistence Query Language)
- **Đặc điểm:** Truy vấn trên các **thực thể (Entity)** và **thuộc tính** thay vì bảng và cột thực tế dưới database (ví dụ: `FROM Medicine m WHERE m.expiryDate < :currentDate`).
- **Ưu điểm:** Độc lập với cơ sở dữ liệu (Database-independent). Hibernate sẽ tự động dịch các câu lệnh HQL thành các câu lệnh SQL phù hợp cho cơ sở dữ liệu mà bạn đang dùng. An toàn trước những thay đổi cấu trúc ở tầng Database.
- **Nhược điểm:** Cần tìm hiểu thêm về cú pháp HQL. Đôi khi những truy vấn siêu phức tạp hoặc đặc thù khó viết bằng HQL hơn là Native Query.

## Tại sao HQL giúp mã nguồn an toàn hơn?
Khi thực hiện thay đổi Database (ví dụ đổi tên cột `expiry_date` thành `expiration`), bạn chỉ cần cập nhật khai báo mapping (ví dụ: `@Column(name = "expiration")`) trên lớp thực thể (`Entity`) trong Java. Toàn bộ các truy vấn sử dụng HQL như `m.expiryDate` vẫn giữ nguyên hoạt động bình thường, giúp dễ dàng duy trì, bảo trì hệ thống và tránh bị lỗi hàng loạt như khi dùng Native Query. Hơn nữa, việc sử dụng tham số ảo (Named Parameters) thông qua dâú hai chấm (ví dụ: `:paramName`) trong HQL cung cấp cơ chế bảo vệ trước tấn công SQL Injection một cách tự nhiên.
