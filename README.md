### Tại sao @Before Advice không thể chặn phương thức gốc?

Việc chỉ sử dụng `System.out.println` trong `@Before` advice không thể ngăn chặn phương thức gốc thực thi vì những lý do sau:

1. **Bản chất của @Before:** Advice này được thiết kế để chạy *trước khi* phương thức mục tiêu (target method) được gọi. Nó không có khả năng can thiệp hoặc thay đổi luồng điều khiển của phương thức gốc.
2. **Luồng thực thi:** Sau khi `verifyUser` hoàn tất (dù có in log hay không), Spring AOP sẽ tự động tiếp tục chuyển quyền điều khiển cho phương thức gốc `addProduct`.
3. **Thiếu cơ chế ngắt:** Để ngăn chặn luồng chạy, cần có một cơ chế làm gián đoạn ngăn xếp thực thi (call stack). Lệnh `System.out.println` chỉ đơn thuần là đẩy dữ liệu ra console, không gây ra bất kỳ hiệu ứng phụ (side-effect) nào làm thay đổi trạng thái của luồng chương trình.

**Kết luận:** Để chặn hành động, chúng ta phải sử dụng **Exception**. Khi một `RuntimeException` được ném ra, nó sẽ lan truyền ngược lên trên, khiến JVM dừng quá trình thực thi tiếp theo của phương thức đó, từ đó bảo vệ hệ thống khỏi các hành động trái phép.

Khi throw new RuntimeException(...) được gọi, Spring AOP sẽ bắt lấy ngoại lệ này ngay lập tức. Phương thức addProduct trong ProductService sẽ không bao giờ được gọi tới, giúp đảm bảo tính bảo mật cho hệ thống.