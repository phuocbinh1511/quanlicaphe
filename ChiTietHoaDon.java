package com.mycompany.quanlicaphe;

public final class ChiTietHoaDon {
    private final SanPham sanPham; // Liên kết với SanPham
    private final int soLuong;
    private final double donGia;
    private final double thanhTien;

    public ChiTietHoaDon(SanPham sanPham, int soLuong) {
        this.sanPham = sanPham;
        this.soLuong = soLuong;
        this.donGia = sanPham.tinhGia(); // Đa hình: lấy giá đã tính phụ phí
        this.thanhTien = tinhThanhTien();
    }
    
    // Getters...
    public SanPham getSanPham() { return sanPham; }
    public double getThanhTien() { return thanhTien; }

    public double tinhThanhTien() {
        return donGia * soLuong;
    }

    public void hienThiChiTiet() {
        System.out.printf("    - %s (%s) x %d: %.0f\n", 
            sanPham.getTenSP(), 
            sanPham.getMaSP(), 
            soLuong, 
            thanhTien);
    }
}