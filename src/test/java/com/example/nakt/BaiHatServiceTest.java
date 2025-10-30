package com.example.nakt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService baiHatService;

    @BeforeEach
    public void setUp() {
        baiHatService = new BaiHatService();
    }

    @Test
    public void case1(){
        BaiHat baiHat = new BaiHat("BH001", "Hay trao cho Anh", "Son Tung", 5f, "Nhac");
        assertTrue(baiHatService.Them(baiHat));
    }

    @Test
    public void case2(){
        BaiHat baiHat = new BaiHat("BH002", "Thien ly oi", "J97", 2f, "Nhac mien Tay");
        assertTrue(baiHatService.Them(baiHat));
    }

    @Test
    public void case3(){
        BaiHat baiHat = new BaiHat("BH003", "Viet Nam", "Ho Ngoc Ha", 3f, "Nhac vang");
        assertTrue(baiHatService.Them(baiHat));
    }

    @Test
    public void case4(){
        BaiHat baiHat = new BaiHat("BH004", "Baby Shark", "Ngoc Anh", 3f, "Nhac thieu nhi");
        assertTrue(baiHatService.Them(baiHat));
    }

    @Test
    public void case5(){
        BaiHat baiHat = new BaiHat("BH005", "Tinh minh la ki", "Hankz", 5f, "Hai Huoc");
        assertTrue(baiHatService.Them(baiHat));
    }

}