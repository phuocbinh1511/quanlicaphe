package com.mycompany.quanlicaphe;

public class ThanhToanTienMat implements IThanhToan {
    private final double tienKhachDua;

    public ThanhToanTienMat(double tienKhachDua) {
        this.tienKhachDua = tienKhachDua;
    }

    @Override
    public boolean thanhToan(double tongTien) { // Triển khai Đa hình
        if (tienKhachDua >= tongTien) {
            System.out.println("  -> thanh toan tien mat thanh cong . Tien thua: " + (tienKhachDua - tongTien));
            return true;
        }
        System.out.println("  -> thanh toan tien mat that bai: khong du tien.");
        return false;
    }

    @Override
    public String getPhuongThuc() {
        return "tien mat";
    }
}