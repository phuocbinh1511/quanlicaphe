package com.mycompany.quanlicaphe;

public class ThanhToanThe implements IThanhToan {
    private final String soThe;

    public ThanhToanThe(String soThe) {
        this.soThe = soThe;
    }

    @Override
    public boolean thanhToan(double tongTien) { // Triển khai Đa hình
        // Giả lập xác thực thẻ thành công nếu có đủ ký tự
        if (soThe != null && soThe.length() >= 10) { 
            System.out.println("  -> Thanh toan thanh cong (The: ***" + soThe.substring(soThe.length() - 4) + ")");
            return true;
        }
        System.out.println("  -> Thanh toan bi that bai: the bi tu choi.");
        return false;
    }

    @Override
    public String getPhuongThuc() {
        return "The tin dung/ATM";
    }
}