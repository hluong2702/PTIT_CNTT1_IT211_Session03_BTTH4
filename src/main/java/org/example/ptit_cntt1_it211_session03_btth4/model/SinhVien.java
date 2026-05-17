package org.example.ptit_cntt1_it211_session03_btth4.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
public class SinhVien {
    private String maSV;
    private String hoTen;
    private double diemTB;

    public SinhVien() {
    }
}

