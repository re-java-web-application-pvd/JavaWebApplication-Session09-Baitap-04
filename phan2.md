Phần 2 – So sánh 2 giải pháp
Tiêu chí	                    Hidden Input	                    Session (@SessionAttributes)
Bảo mật	                        Rất kém (F12 sửa thoải mái)	        Tốt hơn (data ở server)
Độ phức tạp	                    Trung bình (phải truyền qua lại)    Dễ code hơn
RAM Server	                    Không tốn	                        Có nguy cơ phình
️Rủi ro data giả	                Cao	                                Thấp



Kết luận chọn giải pháp
-> Chọn: @SessionAttributes

Lý do:
Form đăng ký → dữ liệu quan trọng (email, info shop)
Không thể để client sửa bằng F12
Chấp nhận trade-off RAM → nhưng xử lý được