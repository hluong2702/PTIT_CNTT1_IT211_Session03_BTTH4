package org.example.ptit_cntt1_it211_session03_btth4.controller;

import org.example.ptit_cntt1_it211_session03_btth4.model.SinhVien;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/sinhvien")
public class SinhVienController {

    @GetMapping(produces = {"application/json", "application/xml"})
    public List<SinhVien> getSinhVienList() {
        List<SinhVien> sinhVienList = new ArrayList<>();

        // Dữ liệu mẫu cứng
        sinhVienList.add(new SinhVien("SV001", "Nguyễn Văn A", 8.5));
        sinhVienList.add(new SinhVien("SV002", "Trần Thị B", 9.0));
        sinhVienList.add(new SinhVien("SV003", "Lê Hoàng C", 7.8));
        sinhVienList.add(new SinhVien("SV004", "Phạm Minh D", 8.2));
        sinhVienList.add(new SinhVien("SV005", "Đỗ Thế E", 9.5));

        return sinhVienList;
    }
}

