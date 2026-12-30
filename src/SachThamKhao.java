import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong,
                        String ngayNhap, double donGia, String nhaXuatBan, double thue) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, ngayNhap, donGia, nhaXuatBan);
        this.thue = kiemTraThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = kiemTraThue(thue);
    }

    @Override
    public void nhap(Scanner scanner) {
        super.nhap(scanner);
        setThue(Double.parseDouble(nhapChuoi(scanner, "Thue (so tien)")));
    }

    @Override
    public void hienThiThongTin() {
        System.out.print(thongTinRieng());
        super.hienThiThongTin();
    }

    private String thongTinRieng() {
        return "STK | Thue: " + thue + " | ";
    }

    private static double kiemTraThue(double thue) {
        if (!Double.isFinite(thue) || thue < 0)
            throw new IllegalArgumentException("Thue phai huu han va khong am.");
        return thue;
    }

    @Override
    public double getThanhTien() {
        return tinhGiaTriNhapKho() + thue;
    }

    @Override
    public void tinhThanhTien() {
        System.out.printf("STK %s: %.2f%n", getMaSach(), getThanhTien());
    }

    @Override
    public String toString() {
        return thongTinRieng() + super.toString();
    }
}
