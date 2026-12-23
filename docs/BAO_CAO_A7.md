# A7 - Quyền lúc chạy

Trịnh Thanh Toàn | 221A010953 | INT421104

Xin quyền camera và thông báo qua Activity Result API, chụp ảnh xem trước và gửi thông báo qua kênh. NC3 mở ứng dụng khi nhấn thông báo, NC4 vẽ sơ đồ luồng quyền.

| Ca | Kết quả thực tế trên máy ảo API 37.1 |
|---|---|
| Cấp quyền camera | Mở camera hệ thống, nhận ảnh xem trước 120×160 |
| Từ chối camera | Lần đầu chuyển sang trạng thái cần giải thích |
| Xin lại camera | Hiện giải thích trước khi yêu cầu lại |
| Quyền bị chặn | Sau từ chối tiếp, hộp thoại có Mở Cài đặt |
| Cấp quyền trong Cài đặt | Cho phép khi dùng ứng dụng; quay lại chụp được ảnh |
| Xoay máy sau chụp | Ảnh xem trước còn sau xoay ngang |
| Android 13+ cấp quyền thông báo | Cho phép qua hộp thoại hệ thống; thông báo hiện trong khay, chạm mở đúng ứng dụng |
| Từ chối thông báo | Chọn từ chối trong hộp thoại hệ thống; quyền vẫn false, ứng dụng phản ánh trạng thái |

```mermaid
flowchart TD
  A[Chọn thao tác] --> B{Đã cấp quyền?}
  B -->|Có| C[Chụp ảnh hoặc gửi thông báo]
  B -->|Chưa| D{Trạng thái quyền}
  D -->|Lần đầu| E[Hiện yêu cầu quyền]
  D -->|Cần giải thích| F[Giải thích rồi xin lại]
  D -->|Bị chặn| G[Mở Cài đặt]
  E --> H{Người dùng cấp?}
  F --> H
  H -->|Có| C
  H -->|Không| I[Báo trạng thái]
```

Chi tiết và 8 ảnh minh chứng: [kiểm thử bổ sung](KIEM_THU_BO_SUNG_2026-12-23.md), [đối chiếu](doi_chieu_camera_thuc.json). Camera hệ thống dùng cảnh ảo của emulator, không dùng stub trả ảnh. Thử bằng package `.remaining` riêng, không đổi quyền ứng dụng chính. Không phát hiện lỗi trong các ca này; chưa có video demo hoặc xác nhận trên điện thoại vật lý.
