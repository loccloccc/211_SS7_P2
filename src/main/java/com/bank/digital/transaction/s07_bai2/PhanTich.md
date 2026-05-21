# PHÂN TÍCH LỖI LOGIC BẢO MẬT TRONG SECURITY ASPECT

## 1. Nguyên nhân @Before Advice không thể chặn phương thức gốc

Trong kiến trúc của **Spring AOP**, `@Before Advice` được thiết kế để chạy trước khi *Join Point* (phương thức gốc) thực thi. Tuy nhiên, hành vi mặc định của luồng chạy tuân theo quy tắc:

* **Trường hợp chạy bình thường:** Nếu mã nguồn bên trong `@Before` không có lỗi, sau khi kết thúc, Spring AOP sẽ tự động nhường quyền điều khiển lại cho phương thức gốc.
* **Vấn đề với Log:** Việc sử dụng `System.out.println` hay `log.info` chỉ đơn thuần là đẩy dữ liệu ra stream đầu ra (Standard Output), nó hoàn toàn **không làm gián đoạn** luồng thực thi (Execution Flow) của Thread hiện tại.



### Cơ chế chặn duy nhất của @Before:
Cách duy nhất để một `@Before Advice` có thể "ngắt đứt" luồng chạy và ngăn không cho phương thức gốc hoạt động là phải **ném ra một Ngoại lệ (Exception)** chưa được bắt (Unhandled Exception) – ví dụ: `AccessDeniedException`.

> Khi ngoại lệ bị ném ra, Stack Trace của Thread bị phá vỡ, Spring AOP sẽ hủy việc gọi phương thức gốc và lập tức đẩy ngoại lệ đó ngược lại cho nơi gọi (Caller).

---

## 2. Hệ quả nghiệp vụ của lỗi hiện tại

Do logic hiện tại chỉ dừng lại ở mức in log cảnh báo mà không ném Exception, hệ thống sẽ gặp các vấn đề sau:

1. **Lỗ hổng Leo thang đặc quyền (Privilege Escalation):** Khi một user không đủ quyền (ví dụ: role "USER" thay vì "ADMIN") gọi hàm `addProduct()`, hệ thống vẫn ghi log từ chối nhưng ngay sau đó vẫn đẩy dữ liệu vào Database thành công.
2. **Vô hiệu hóa cơ chế Security:** Cơ chế phân quyền bằng AOP trở nên vô tác dụng, tạo ra một cảm giác bảo mật giả (Security Theater) vì log thì báo "chặn" nhưng hành động thực tế vẫn xảy ra.

---