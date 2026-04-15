package org.example.java_web_session8_bai1.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressDTO {
    @NotBlank(message = "Tên không được để trống")
    private String receiverName;

    @NotBlank(message = "Địa chỉ không được để trống")
    private String detailAddress;

    //getter - setter...
}


//(1) Lọt khoảng trắng vào Database
//Đang dùng
//@NotNull
//private String receiverName;

//<=> @NotNull chỉ kiểm tra giá trị khác null
//không kiểm tra chuỗi rỗng ("") hoặc toàn khoảng trắng (" ")
// -> " " vẫn hợp lệ và lưu vào DB -> địa chỉ trắng

//(2) Không chặn request từ Postman -> lỗi 500
//Trong Controller:
//public ResponseEntity<String> updateAddress(@RequestBody AddressDto addressDto)

//<=> Vì chưa dùng @Valid hoặc @Validated -> Bean Validation không được kích hoạt
//=> Dữ liệu sai vẫn đi vào logic bên trong
//Có thể gây lỗi runtime -> lỗi 500
