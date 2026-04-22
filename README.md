# Phân tích HQL và Native Query

## So sánh HQL và Native Query
- **HQL (Hibernate Query Language)**: Chạy trên các đối tượng Entity của ứng dụng. Mọi truy vấn đều sử dụng tên class và thuộc tính của object.
- **Native Query (SQL thuần)**: Chạy trên cấu trúc thực tế của cơ sở dữ liệu. Mọi truy vấn sử dụng tên bảng và tên cột của database.

## Tại sao HQL lại giúp mã nguồn an toàn hơn khi cấu hình Database thay đổi?
- **Độc lập nền tảng Database**: HQL do Hibernate xử lý, giúp chuyển đổi mã truy vấn sang mã SQL (SQL Dialect) tương ứng với từng hệ quản trị cơ sở dữ liệu. Nếu cần thay đổi như từ MySQL sang PostgreSQL, code Java không cần chỉnh sửa.
- **Tránh phụ thuộc cấu trúc vật lý**: HQL truy cập qua các Entity, nếu một cột trong Database thay đổi tên nhưng mapping trong Entity (ví dụ cấu hình `@Column(name="...")`) được duy trì chính xác, code HQL trong ứng dụng không hề bị lỗi so với việc hardcode tên cột trong Native SQL. 
- **Type-safe (An toàn kiểu)**: Khi làm việc với HQL kết hợp các kỹ thuật bind parameters (ẩn danh hay định danh `:paramName`), chúng ta đảm bảo được kiểu dữ liệu truyền vào chính xác cho DB mà không lo việc mapping tay lỗi hay rủi ro SQL Injection.
