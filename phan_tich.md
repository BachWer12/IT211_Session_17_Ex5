Phần 1 – Phân tích logic

1. Kết hợp URL-based Authorization và Method-level Authorization

Trong Spring Security, việc chỉ sử dụng một trong hai phương pháp là chưa đủ cho hệ thống Game Arcade có nhiều vai trò và quy tắc nghiệp vụ phức tạp.

A. URL-based Authorization (requestMatchers)

Được cấu hình trong SecurityConfig để bảo vệ ở tầng đầu tiên.

Ví dụ:

* /games/**, /profile/** → yêu cầu đăng nhập.
* /moderator/** → chỉ GAME_MODERATOR hoặc ADMIN.
* /admin/** → chỉ ADMIN.

Ưu điểm

* Chặn truy cập trái phép ngay từ Security Filter Chain.
* Hiệu năng tốt vì request bị từ chối trước khi vào Controller.
* Dễ nhìn thấy chính sách bảo mật tổng thể của hệ thống.

Nhược điểm

* Không xử lý được các điều kiện nghiệp vụ phức tạp.
* Không thể kiểm tra dữ liệu động như:
   * Người dùng có phải chủ bình luận không?
   * Moderator có quản lý game đó không?
   * User có đang sửa profile của chính mình không?

⸻

B. Method-level Authorization (@PreAuthorize, @Secured)

Được đặt trực tiếp trên các phương thức Controller hoặc Service.

Ưu điểm

* Kiểm soát chi tiết theo nghiệp vụ.
* Hỗ trợ SpEL để kiểm tra dữ liệu đầu vào.
* Giảm nguy cơ bỏ sót khi nhiều API dùng chung URL.

Ví dụ: @PreAuthorize("#userId == authentication.principal.id or hasRole('ADMIN')")

Chỉ cho phép:

* Chủ tài khoản sửa thông tin của mình.
* Hoặc ADMIN.

Nhược điểm

* Nếu lạm dụng có thể làm code khó đọc.
* Không nên dùng để thay thế hoàn toàn URL Security.

⸻

2. Chiến lược đề xuất

Áp dụng mô hình bảo mật nhiều lớp (Defense in Depth):

Lớp 1: SecurityConfig

Sử dụng requestMatchers() để:

* Phân vùng hệ thống.
* Chặn truy cập trái phép sớm nhất.

Lớp 2: Controller/Service

Sử dụng:

* @Secured cho các rule đơn giản theo role.
* @PreAuthorize cho các rule nghiệp vụ phức tạp.

