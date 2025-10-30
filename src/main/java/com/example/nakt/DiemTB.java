package com.example.nakt;

public class DiemTB {
    public String TinhDiemTB(Double diem) {
        if(diem < 0 || diem > 10){
            throw new IllegalArgumentException("Diem chi duoc nam trong tu 0 - 10");
        }

        if (diem >= 9.0) {
            return "Xuat Sac";
        }else if (diem >= 7.0) {
            return "Gioi";
        }else if (diem >= 5.0) {
            return "Trung Binh";
        }else {
            return "Yeu";
        }
    }
}
