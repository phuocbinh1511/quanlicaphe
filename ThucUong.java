package com.mycompany.quanlicaphe;

public class ThucUong extends SanPham { // Kế thừa
    private final String loaiSize; 
    private final boolean themDuong;
    private static final double PHI_SIZE_M = 5000;
    private static final double PHI_SIZE_L = 10000;

    public ThucUong(String maSP, String tenSP, double giaCoBan, String loaiSize, boolean themDuong) {
        super(maSP, tenSP, giaCoBan);
        this.loaiSize = loaiSize;
        this.themDuong = themDuong;
    }

    @Override
    public double tinhGia() { // Đa hình (Polymorphism)
        double gia = getGiaCoBan();
        if ("M".equalsIgnoreCase(loaiSize)) {
            gia += PHI_SIZE_M;
        } else if ("L".equalsIgnoreCase(loaiSize)) {
            gia += PHI_SIZE_L;
        }
        return gia;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("  - Size: " + loaiSize + ", Them duong: " + (themDuong ? "Co" : "Khong") + ", Gia cuoi: " + tinhGia());
    }
}