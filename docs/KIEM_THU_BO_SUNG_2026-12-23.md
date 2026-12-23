# Kiểm thử bổ sung A7 — 23/12/2026

Máy ảo Medium Phone API 37.1; applicationId thử riêng `vn.edu.vhu.ltdd.a7permission.remaining`. Không thay đổi quyền của ứng dụng A7 chính.

| Ca | Quan sát thật |
|---|---|
| Từ chối camera lần đầu | App hiện giải thích “Vì sao cần quyền này?” |
| Xin lại và từ chối lần cuối | Android dùng nút deny-and-don't-ask-again; app hiện “Quyền đang bị chặn” |
| Mở Cài đặt, bật Camera | Bật “Allow only while using the app”; mở lại A7 hiển thị CAMERA ĐÃ CẤP |
| Chụp ảnh | Mở `com.android.camera2`, bấm Shutter rồi Done; app nhận ảnh **120×160** |
| Xoay sau chụp | Preview/thông tin ảnh còn nguyên; đã trả cấu hình xoay về ban đầu |
| Cho phép thông báo | Chọn Allow ở dialog hệ thống; thông báo xuất hiện trong khay |
| Chạm thông báo | Quay lại đúng A7 qua PendingIntent |
| Từ chối thông báo | Sau reset quyền của bản thử, chọn Don't allow; hệ thống xác nhận POST_NOTIFICATIONS=false |

Hai ca từ chối/giải thích camera được ghi nhận ở phiên trước; phiên tiếp nối hoàn tất bật từ Cài đặt, camera, xoay và thông báo. Mã ứng dụng không đổi giữa các ca. Đây là camera hệ thống trên **máy ảo**, không phải camera của thiết bị vật lý; không dùng Espresso Intents stub trong loạt ca này.

[Đối chiếu máy đọc](doi_chieu_camera_thuc.json). Minh chứng theo thứ tự:

- [Từ chối và giải thích](minh_chung/bo_sung_01_tu_choi_giai_thich.png), [bị chặn](minh_chung/bo_sung_02_bi_chan.png).
- [Cấp từ Cài đặt](minh_chung/bo_sung_03_cap_tu_cai_dat.png), [ảnh thực nhận](minh_chung/bo_sung_04_camera_thuc.png), [sau xoay](minh_chung/bo_sung_05_camera_xoay.png).
- [Khay thông báo](minh_chung/bo_sung_06_thong_bao.png), [chạm quay lại app](minh_chung/bo_sung_07_cham_thong_bao.png), [từ chối thông báo](minh_chung/bo_sung_08_tu_choi_thong_bao.png).

XML đi kèm từng ảnh là hierarchy lấy trực tiếp từ thiết bị thử. Chưa xác nhận hành vi trên các API/thiết bị vật lý khác hoặc giữ ảnh qua tiến trình bị hệ thống hủy.
