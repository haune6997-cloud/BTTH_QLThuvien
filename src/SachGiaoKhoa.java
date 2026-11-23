import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        while (true) {
            System.out.print("Nhap tinh trang (moi / cu): ");
            String tt = sc.nextLine().trim();
            if (tt.equalsIgnoreCase("moi") || tt.equalsIgnoreCase("mới")) {
                this.tinhTrang = "moi";
                break;
            } else if (tt.equalsIgnoreCase("cu") || tt.equalsIgnoreCase("cũ")) {
                this.tinhTrang = "cu";
                break;
            } else {
                System.out.println("Tinh trang khong hop le! Vui long nhap 'moi' hoac 'cu'.");
            }
        }
    }

    @Override
    public double tinhThanhTien() {
        if ("moi".equalsIgnoreCase(tinhTrang)) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Loai: SGK | Tinh trang: %s%n", tinhTrang);
    }
}