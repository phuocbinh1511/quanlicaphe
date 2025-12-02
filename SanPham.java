package com.mycompany.quanlicaphe;

// Lớp cha trừu tượng (Abstract)
public abstract class SanPham {
    private final String maSP;
    private final String tenSP;
    private final double giaCoBan;

    public SanPham(String maSP, String tenSP, double giaCoBan) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.giaCoBan = giaCoBan;
    }

    // Getters công khai (Đóng gói)
    public String getMaSP() {
        return maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public double getGiaCoBan() {
        return giaCoBan;
    }

    // Phương thức trừu tượng (Abstraction) - Bắt buộc lớp con triển khai
    public abstract double tinhGia();

    public void hienThiThongTin() {
        System.out.println("  - Ma SP: " + maSP + ", Ten: " + tenSP + ", Gia co ban: " + giaCoBan);
    }
}