/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quanlicaphe;

import java.util.List;
import java.util.ArrayList;

public class HoaDon {
    private final String maHD;
    private final String ngayLap;
    private double tongTien;
    private final List<ChiTietHoaDon> dsChiTiet; // Hợp thành (Composition)
    private final IThanhToan phuongThucTT;      // Sử dụng IThanhToan

    public HoaDon(String maHD, String ngayLap, IThanhToan phuongThucTT) {
        this.maHD = maHD;
        this.ngayLap = ngayLap;
        this.dsChiTiet = new ArrayList<>();
        this.phuongThucTT = phuongThucTT;
    }

    public void themChiTiet(ChiTietHoaDon ct) {
        dsChiTiet.add(ct);
        tinhTongTien();
    }

    public double tinhTongTien() {
        double tong = 0;
        for (ChiTietHoaDon ct : dsChiTiet) {
            tong += ct.getThanhTien();
        }
        this.tongTien = tong;
        return tong;
    }

    public boolean xuLyThanhToan() {
        System.out.println("=> bat dau thanh toan hoa don " + maHD + " (Tong: " + tongTien + ")");
        return phuongThucTT.thanhToan(tongTien); // Gọi phương thức Đa hình
    }
    
    public double getTongTien() { return tongTien; }

    public void hienThiHoaDon() {
        System.out.println("\n--- Hoa don: " + maHD + " ---");
        System.out.println("Ngay lap: " + ngayLap);
        System.out.println("Phuong thuc: " + phuongThucTT.getPhuongThuc());
        System.out.println("Chi tiet:");
        for (ChiTietHoaDon ct : dsChiTiet) {
            ct.hienThiChiTiet();
        }
        System.out.println("-------------------------");
        System.out.println("TONG CONG: " + tongTien + " VND");
        System.out.println("-------------------------\n");
    }
}