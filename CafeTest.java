package com.mycompany.quanlicaphe;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CafeTest {
    
    // Khoi tao cac doi tuong va du lieu mau
    private static final Quanlicaphe manager = new Quanlicaphe();
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        khoiTaoDuLieuMau();
        
        int luaChon = -1;
        while (luaChon != 0) {
            hienThiMenu();
            System.out.print("Nhap lua chon cua ban: ");
            if (scanner.hasNextInt()) {
                luaChon = scanner.nextInt();
                scanner.nextLine(); // Doc ky tu xuong dong
                xuLyLuaChon(luaChon);
            } else {
                System.err.println("LOI: Vui long nhap so.");
                scanner.next(); // Bo qua dau vao khong hop le
            }
        }
        System.out.println("Da thoat chuong trinh Quan ly Quan Ca phe.");
    }

    // --- CAC HAM TIEN ICH ---

    private static void khoiTaoDuLieuMau() {
        System.out.println("--- KHOI TAO DU LIEU MAU ---");
        manager.themSanPham(new ThucUong("CF01", "Ca phe den da", 20000, "M", false));
        manager.themSanPham(new ThucUong("TD02", "Tra dao", 35000, "L", true));
        manager.themSanPham(new ThucAn("BA03", "Banh pho mai", 40000, true, "05/12/2025"));
        System.out.println("Da them 3 san pham mau vao danh muc.\n");
    }

    private static void hienThiMenu() {
        System.out.println("================= MENU QUAN LY QUAN CA PHE =================");
        System.out.println("1. Hien thi toan bo Danh muc San pham");
        System.out.println("2. Them San pham moi"); // Chuc nang moi
        System.out.println("3. Xoa San pham theo Ma"); // Chuc nang moi
        System.out.println("4. TAO HOA DON (Nhap tay Ma SP va thanh toan)"); // Chuc nang chinh
        System.out.println("5. Bao cao Doanh thu da ghi nhan");
        System.out.println("6. Luu du lieu vao file ");
        System.out.println("0. Thoat chuong trinh");
        System.out.println("==========================================================");
    }

    private static void xuLyLuaChon(int luaChon) {
        switch (luaChon) {
            case 1 -> hienThiDanhSachSP();
            case 2 -> themSanPhamMoi();
            case 3 -> xoaSanPhamTheoMa();
            case 4 -> thucHienGiaoDichNhapTay(); // Thay thế hàm demo
            case 5 -> baoCaoDoanhThu();
            case 6 -> manager.writeData("sanpham_data.txt", new ArrayList<>(manager.getDanhSachSanPham()));
            case 0 -> {
            }
            default -> System.err.println("Lua chon khong hop le. Vui long chon lai.");
        }
    }
    
    // --- CHUC NANG 1: HIEN THI DANH SACH SAN PHAM ---
    
    private static void hienThiDanhSachSP() {
        System.out.println("\n--- DANH MUC SAN PHAM ---");
        for (SanPham sp : manager.getDanhSachSanPham()) {
            sp.hienThiThongTin();
        }
        System.out.println("---------------------------\n");
    }
    
    // --- CHUC NANG 2: THEM SAN PHAM MOI ---
    
    private static void themSanPhamMoi() {
        System.out.println("\n--- THEM SAN PHAM MOI ---");
        System.out.print("Chon loai san pham (1: Thuc Uong, 2: Thuc An): ");
        try {
            int loai = Integer.parseInt(scanner.nextLine());
            System.out.print("Nhap Ma SP: ");
            String maSP = scanner.nextLine();
            System.out.print("Nhap Ten SP: ");
            String tenSP = scanner.nextLine();
            System.out.print("Nhap Gia Co Ban: ");
            double giaCoBan = Double.parseDouble(scanner.nextLine());
            
            SanPham sp = null;
            switch (loai) {
                case 1 -> {
                    System.out.print("Nhap Size (S/M/L): ");
                    String size = scanner.nextLine();
                    System.out.print("Co them duong khong (true/false): ");
                    boolean duong = Boolean.parseBoolean(scanner.nextLine());
                    sp = new ThucUong(maSP, tenSP, giaCoBan, size, duong);
                }
                case 2 -> {
                    System.out.print("Co phuc vu Nong khong (true/false): ");
                    boolean nongLanh = Boolean.parseBoolean(scanner.nextLine());
                    System.out.print("Nhap Ngay Het Han (dd/mm/yyyy): ");
                    String hetHan = scanner.nextLine();
                    sp = new ThucAn(maSP, tenSP, giaCoBan, nongLanh, hetHan);
                }
                default -> {
                    System.err.println("Loai san pham khong hop le.");
                    return;
                }
            }
            
            manager.themSanPham(sp);
            System.out.println("Da them san pham thanh cong: " + tenSP);
            sp.hienThiThongTin();
        } catch (NumberFormatException e) {
            System.err.println("LOI: Nhap sai dinh dang du lieu, vui long thu lai.");
        }
        System.out.println("---------------------------\n");
    }
    
    // --- CHUC NANG 3: XOA SAN PHAM ---
    
    private static void xoaSanPhamTheoMa() {
        System.out.println("\n--- XOA SAN PHAM ---");
        System.out.print("Nhap Ma San pham can xoa: ");
        String maSP = scanner.nextLine();
        
        SanPham spCanXoa = null;
        for (SanPham sp : manager.getDanhSachSanPham()) {
            if (sp.getMaSP().equalsIgnoreCase(maSP)) {
                spCanXoa = sp;
                break;
            }
        }

        if (spCanXoa != null) {
            manager.xoaSanPham(maSP);
            System.out.println("Da xoa san pham thanh cong:");
            spCanXoa.hienThiThongTin();
        } else {
            System.err.println("LOI: Khong tim thay San pham voi Ma: " + maSP);
        }
        System.out.println("---------------------------\n");
    }
    
    // --- CHUC NANG 4: TAO HOA DON (NHAP TAY VA TINH TONG TIEN) ---
    
    private static void thucHienGiaoDichNhapTay() {
        System.out.println("\n--- TAO GIAO DICH MOI (NHAP TAY) ---");
        List<ChiTietHoaDon> dsMua = new ArrayList<>();
        String maSP;

        // --- 1. Nhap danh sach mua hang ---
        while (true) {
            System.out.print("Nhap Ma SP (hoac nhap 'XONG' de ket thuc): ");
            maSP = scanner.nextLine().trim();

            if (maSP.equalsIgnoreCase("XONG")) {
                break;
            }

            // Tim san pham trong danh muc
            SanPham sp = manager.timSanPhamTheoMa(maSP); 

            if (sp == null) {
                System.err.println(">> LOI: Ma SP khong ton tai. Vui long kiem tra lai.");
                continue;
            }

            System.out.print("Nhap So luong mua cho [" + sp.getTenSP() + "]: ");
            int soLuong;
            try {
                soLuong = Integer.parseInt(scanner.nextLine());
                if (soLuong <= 0) {
                    throw new Exception("So luong phai lon hon 0.");
                }
                // Tao chi tiet hoa don: He thong tu dong tinh gia
                dsMua.add(new ChiTietHoaDon(sp, soLuong));
                System.out.println(">> Da them: " + soLuong + " x " + sp.getTenSP());

            } catch (Exception e) {
                System.err.println(">> LOI: So luong khong hop le hoac du lieu nhap sai.");
            }
        }
        
        if (dsMua.isEmpty()) {
            System.out.println("-> Khong co san pham nao duoc them. Huy giao dich.");
            return;
        }

        // --- 2. Tinh Tong tien ---
        double tongTienHD = 0;
        for (ChiTietHoaDon ct : dsMua) {
            tongTienHD += ct.getThanhTien();
        }
        
        System.out.println("\n--- CHUYEN SANG THANH TOAN ---");
        System.out.printf("TONG TIEN CAN THANH TOAN: %.0f VND\n", tongTienHD);
        
        // --- 3. Chon phuong thuc thanh toan va Tao Hoa don ---
        
        System.out.print("Chon phuong thuc thanh toan (1: Tien mat, 2: The): ");
        
        int pt_chon = -1;
        try {
            pt_chon = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println(">> LOI: Lua chon khong hop le. Huy giao dich.");
            return;
        }
        
        IThanhToan pttt;
        switch (pt_chon) {
            case 1 -> {
                System.out.print("Nhap so tien khach dua: ");
                double tienKhachDua = 0;
                try {
                    tienKhachDua = Double.parseDouble(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.err.println(">> LOI: So tien nhap vao khong hop le.");
                    return;
                }   pttt = new ThanhToanTienMat(tienKhachDua);
            }
            case 2 -> {
                System.out.print("Nhap so the (10 ky tu tro len): ");
                String soThe = scanner.nextLine();
                pttt = new ThanhToanThe(soThe);
            }
            default -> {
                System.err.println(">> LOI: Phuong thuc thanh toan khong hop le. Huy giao dich.");
                return;
            }
        }

        // --- 4. Thuc hien tao Hoa don chinh thuc ---
        HoaDon hd = manager.taoHoaDon(dsMua, pttt);
        if (hd != null) {
            hd.hienThiHoaDon();
            System.out.println("--- Giao dich da duoc luu vao he thong ---");
        } else {
            System.err.println("Giao dich that bai va KHONG duoc luu.");
        }
    }

    // --- CHUC NANG 5: BAO CAO DOANH THU ---
    
    private static void baoCaoDoanhThu() {
        System.out.println("\n--- BAO CAO DOANH THU ---");
        System.out.printf("TONG DOANH THU DA GHI NHAN: %.0f VND\n", manager.baoCaoDoanhThu());
        System.out.println("--------------------------\n");
    }
}