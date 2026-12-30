import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrangMoiCu;

    public SachGiaoKhoa() {
        super();
        this.tinhTrangMoiCu = "moi";
    }

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong,
                        String ngayNhap, double donGia, String nhaXuatBan, String tinhTrangMoiCu) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, ngayNhap, donGia, nhaXuatBan);
        this.tinhTrangMoiCu = kiemTraTinhTrangMoiCu(tinhTrangMoiCu);
    }

    public String getTinhTrangMoiCu() {
        return tinhTrangMoiCu;
    }

    public void setTinhTrangMoiCu(String tinhTrangMoiCu) {
        this.tinhTrangMoiCu = kiemTraTinhTrangMoiCu(tinhTrangMoiCu);
    }

    @Override
    public void nhap(Scanner scanner) {
        super.nhap(scanner);
        setTinhTrangMoiCu(nhapChuoi(scanner, "Moi/cu"));
    }

    @Override
    public void hienThiThongTin() {
        System.out.print(thongTinRieng());
        super.hienThiThongTin();
    }

    private String thongTinRieng() {
        return "SGK | Tinh trang: " + tinhTrangMoiCu + " | ";
    }

    private static String kiemTraTinhTrangMoiCu(String tinhTrangMoiCu) {
        String tt = kiemTraChuoi(tinhTrangMoiCu, "Tinh trang");
        if (tt.equalsIgnoreCase("moi") || tt.equalsIgnoreCase("m\u1edbi")) return "moi";
        else if (tt.equalsIgnoreCase("cu") || tt.equalsIgnoreCase("c\u0169")) return "cu";
        throw new IllegalArgumentException("Tinh trang phai la moi hoac cu.");
    }

    @Override
    public double getThanhTien() {
        return tinhGiaTriNhapKho() * (tinhTrangMoiCu.equals("moi") ? 1 : 0.5);
    }

    @Override
    public void tinhThanhTien() {
        System.out.printf("SGK %s: %.2f%n", getMaSach(), getThanhTien());
    }

    @Override
    public String toString() {
        return thongTinRieng() + super.toString();
    }
}
