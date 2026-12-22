# A7 - Quyền lúc chạy

Trịnh Thanh Toàn | 221A010953 | INT421104

Xin quyền camera và thông báo qua Activity Result API, chụp ảnh xem trước và gửi thông báo qua kênh. NC3 mở ứng dụng khi nhấn thông báo, NC4 vẽ sơ đồ luồng quyền.

| Ca | Kết quả dự kiến |
|---|---|
| Cấp quyền camera | Mở chụp ảnh |
| Từ chối camera | Hiện hướng dẫn theo trạng thái |
| Xin lại camera | Hiện giải thích khi Android yêu cầu |
| Quyền bị chặn | Có đường dẫn tới Cài đặt |
| Cấp quyền trong Cài đặt | Thao tác tiếp theo dùng quyền đã cấp |
| Android 13+ cấp quyền thông báo | Gửi thông báo, chạm để mở ứng dụng |
| Từ chối thông báo | Không gửi, giải thích hoặc dẫn tới Cài đặt |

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

Chưa chạy kiểm thử trên máy ảo. Bổ sung kết quả thực tế, ảnh không có con trỏ và video sau khi chạy.
