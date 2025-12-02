package com.mycompany.quanlicaphe;

public class ThucAn extends SanPham { // Kế thừa
    private final boolean nongLanh; // True = Nóng (phụ phí)
    private final String ngayHetHan; 
    private static final double PHI_LAM_NONG = 3000;

    public ThucAn(String maSP, String tenSP, double giaCoBan, boolean nongLanh, String ngayHetHan) {
        super(maSP, tenSP, giaCoBan);
        this.nongLanh = nongLanh;
        this.ngayHetHan = ngayHetHan;
    }

    @Override
    public double tinhGia() { // Đa hình (Polymorphism)
        double gia = getGiaCoBan();
        if (nongLanh) {
            gia += PHI_LAM_NONG;
        }
        return gia;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("  - Trang thai: " + (nongLanh ? "Nong" : "Lanh") + ", het han: " + ngayHetHan + ", Gia cuoi: " + tinhGia());
    }
}