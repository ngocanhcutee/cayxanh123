package com.example.nakt;

import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> listBaiHat = new ArrayList<>();

    public Boolean Them(BaiHat dsbh) {
        if (dsbh.getThoiLuong() < 2 || dsbh.getThoiLuong() > 6) {
            throw new IllegalArgumentException("Thoi luong chi duoc nam trong tu 2p - 6p");
        }

        if(dsbh.getMa() == "" || dsbh.getTen() == "" || dsbh.getTenCaSi() == "" || dsbh.getTheLoai() == "" || dsbh.getThoiLuong().toString() == ""){
            throw new IllegalArgumentException("Cac truong khong duoc de trong");
        }
        listBaiHat.add(dsbh);
        return true;
    }
}
