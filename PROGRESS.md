# Tiến độ dự án V254 Cast TV Sandbox

Cập nhật ngày 30/11/2026.

## Trạng thái hiện tại

Dự án đang ở giai đoạn dựng nền Android. Khi mở app, Android vào thẳng `MainActivity`. Màn chính hiện vẫn hiển thị “Hello World!”. Tính năng tìm TV, kết nối và phản chiếu màn hình chưa được triển khai.

Repo dự án dùng nhánh `main`. Commit nền của repo mới là `7b80177`. [Repo GitHub](https://github.com/SENG-TRAN/V254---Cast-TV-Mirror-Screen-to-TV---Sandbox)

## Việc đã làm

| Hạng mục | Cách thực hiện | Kiểm tra |
| --- | --- | --- |
| Gỡ quảng cáo | Xóa phần tải và hiển thị banner, quảng cáo toàn màn hình khi bấm Back, SDK quảng cáo và mediation, cấu hình vị trí quảng cáo và các layout liên quan. | Build debug và unit test đã chạy thành công cho cả hai flavor sau khi gỡ. |
| Gỡ màn Welcome Back | Thay lớp ứng dụng nền của SDK bằng Android `Application`, bỏ cấu hình luồng Welcome Back. Activity khởi chạy vẫn là `MainActivity`. | Đã kiểm tra cấu hình khởi chạy trong manifest. Chưa kiểm tra lại luồng trên thiết bị trong lần cập nhật này. |
| Đổi tên hiển thị | Cập nhật `app_name` trong `app/src/main/res/values/strings.xml` thành **V254 - Cast TV: Mirror Screen to TV - Sandbox**. Manifest lấy tên app từ resource này. | Đã đối chiếu resource và manifest. Chưa xác nhận tên hiển thị trên thiết bị. |
| Tạo repo riêng cho dự án | Workspace hiện theo dõi `origin/main` của repo V254, với commit nền `7b80177`. | Đã đối chiếu nhánh, remote và commit trong workspace. |

## Tiếp theo

- [ ] Xác định loại TV và giao thức cần hỗ trợ.
- [ ] Làm màn chính và luồng tìm, chọn, kết nối TV.
- [ ] Triển khai phản chiếu màn hình và kiểm tra trên điện thoại với TV thật.

## Bắt đầu phiên vibe coding tiếp theo

1. Chạy `git status -sb` và `git log -5 --oneline` để đối chiếu trạng thái thực tế với file này. Giữ các thay đổi đang dở trong workspace.
2. Khi làm màn chính, bắt đầu từ [MainActivity.kt](app/src/main/java/com/example/v427_flashlight_sanbox/MainActivity.kt) và [activity_main.xml](app/src/main/res/layout/activity_main.xml). Xem [BaseActivity.kt](app/src/main/java/com/example/v427_flashlight_sanbox/base/BaseActivity.kt) nếu cần sửa cách đặt layout hoặc xử lý thanh hệ thống.
3. Khi làm tính năng Cast, chốt loại TV hoặc thiết bị nhận để thử trước. Ghi giao thức đã chọn và lý do ngay khi có quyết định để phiên sau có thể tiếp tục từ cùng giả định.
4. Giữ luồng mở thẳng vào màn chính và kiểm tra cả hai flavor nếu thay đổi manifest, dependencies hoặc cấu hình build.

## Ghi lại sau mỗi phiên

Thêm một mục ngắn ngay khi kết thúc phiên. Cập nhật **Trạng thái hiện tại** nếu hành vi app đổi và đánh dấu mục **Tiếp theo** khi đã kiểm tra xong.

```text
Ngày và mục tiêu
Đã làm — hành vi người dùng thấy và các file chính đã sửa
Cách làm — quyết định kỹ thuật, lý do và điều kiện để chạy lại
Kiểm tra — lệnh hoặc thao tác đã chạy, kết quả, phần chưa thử
Đang dở — bước cụ thể để tiếp tục và trở ngại nếu có
Commit hoặc PR — nếu đã có
```

Để chạy lại build debug và unit test từ thư mục gốc trên Windows:

```powershell
.\gradlew.bat :app:assembleDebug :app:test
```
