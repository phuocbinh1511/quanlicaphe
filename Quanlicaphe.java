package com.mycompany.quanlicaphe;

import java.util.ArrayList;
import java.util.List;

public class Quanlicaphe implements IReadWrite { // Triển khai IReadWrite
    final List<SanPham> danhSachSanPham;
    final List<HoaDon> danhSachHoaDon;

    public Quanlicaphe() {
        this.danhSachSanPham = new ArrayList<>();
        this.danhSachHoaDon = new ArrayList<>();
    }

    // Chức năng quản lý Sản phẩm
    public void themSanPham(SanPham sp) {
        danhSachSanPham.add(sp);
    }

    public void xoaSanPham(String maSP) {
        danhSachSanPham.removeIf(sp -> sp.getMaSP().equals(maSP));
    }

    // Chức năng kinh doanh
    public HoaDon taoHoaDon(List<ChiTietHoaDon> dsMuaHang, IThanhToan pttt) {
        String maHD = "HD" + (danhSachHoaDon.size() + 1);
        String ngayLap = "01/12/2025";
        
        HoaDon hd = new HoaDon(maHD, ngayLap, pttt);
        for (ChiTietHoaDon ct : dsMuaHang) {
            hd.themChiTiet(ct);
        }

        if (hd.xuLyThanhToan()) {
            danhSachHoaDon.add(hd);
            return hd;
        } else {
            System.out.println("!!! khong the tao hoa don do thanh toan that bai.");
            return null;
        }
    }

    public double baoCaoDoanhThu() {
        double tong = 0;
        for (HoaDon hd : danhSachHoaDon) {
            tong += hd.getTongTien();
        }
        return tong;
    }
    // Trong lớp Quanlicaphe.java

// ... các phương thức khác ...

public SanPham timSanPhamTheoMa(String maSP) {
    for (SanPham sp : danhSachSanPham) {
        if (sp.getMaSP().equalsIgnoreCase(maSP)) {
            return sp;
        }
    }
    return null; // Trả về null nếu không tìm thấy
}

// ... các phương thức khác ...

    // Triển khai IReadWrite (Abstraction)
    @Override
    public List<Object> readData(String fileName) {
        System.out.println("Đang đọc dữ liệu từ file: " + fileName + " (Mô phỏng)...");
        // Logic đọc và chuyển đổi đối tượng thực tế sẽ ở đây
        return new ArrayList<>();
    }

    @Override
    public void writeData(String fileName, List<Object> data) {
        // Logic ghi danh sách dữ liệu vào file sẽ ở đây
        System.out.println("Đang ghi " + data.size() + " mục vào file: " + fileName + " (Mô phỏng)...");
    }
    
    public List<SanPham> getDanhSachSanPham() { return danhSachSanPham; }
}