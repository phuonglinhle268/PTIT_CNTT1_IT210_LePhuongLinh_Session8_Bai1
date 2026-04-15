package org.example.java_web_session8_bai1.controller;

import jakarta.validation.Valid;
import org.example.java_web_session8_bai1.dto.AddressDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(
            @Valid @RequestBody AddressDTO addressDto) {

        // Logic lưu database ở đây

        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}