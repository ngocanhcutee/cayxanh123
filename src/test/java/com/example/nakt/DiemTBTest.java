package com.example.nakt;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiemTBTest {
    DiemTB ktra = new DiemTB();

    @Test
    public void Test1() {
        assertEquals("Xuat Sac", ktra.TinhDiemTB(9.0));
    }

    @Test
    public void Test2() {
        assertEquals("Gioi", ktra.TinhDiemTB(8.0));
    }

    @Test
    public void Test3() {
        assertEquals("Trung Binh", ktra.TinhDiemTB(6.0));
    }

    @Test
    public void Test4() {
        assertEquals("Yeu", ktra.TinhDiemTB(3.0));
    }

    @Test
    public void Test5() {
        assertThrows(IllegalArgumentException.class, () -> ktra.TinhDiemTB(-1.0));
    }
}