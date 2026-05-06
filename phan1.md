Phần 1 – 2 cách mang dữ liệu xuyên suốt 3 bước
 Giải pháp 1: Dùng <input type="hidden"> (đẩy qua lại giữa Client ↔ Server)

Ý tưởng:

Sau mỗi bước, bạn render lại form tiếp theo
Nhét toàn bộ dữ liệu đã nhập vào các field ẩn

Ví dụ (Thymeleaf – bước 2):

<form action="/step-2" method="post">
    <!-- dữ liệu từ bước 1 -->
    <input type="hidden" name="fullName" th:value="${form.fullName}" />
    <input type="hidden" name="email" th:value="${form.email}" />

    <!-- nhập bước 2 -->
    <input type="text" name="shopName" />
    <button type="submit">Tiếp</button>
</form>

 Mỗi bước = gửi lại toàn bộ data + data mới

 Giải pháp 2: Dùng @SessionAttributes (giữ ở Server)
Ý tưởng:

Lưu object form vào session
Mỗi bước update thêm dữ liệu
Bước 3 → lấy full data → lưu DB