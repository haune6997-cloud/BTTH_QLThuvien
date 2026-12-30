import java.util.Scanner;
import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private String ngayNhap;
    private String nhaXuatBan;
    private int namXuatBan;
    private int soLuong;
    private double donGia;
    private static final DateTimeFormatter DINH_DANG =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    protected Sach() {
    }

    protected Sach(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong,
                   String ngayNhap, double donGia, String nhaXuatBan) {
        this.maSach = kiemTraChuoi(maSach, "Ma");
        this.tieuDe = kiemTraChuoi(tieuDe, "Tieu de");
        this.tacGia = kiemTraChuoi(tacGia, "Tac gia");
        this.namXuatBan = kiemTraNamXuatBan(namXuatBan);
        this.soLuong = kiemTraSoLuong(soLuong);
        this.ngayNhap = kiemTraNgayNhap(ngayNhap);
        this.donGia = kiemTraDonGia(donGia);
        this.nhaXuatBan = kiemTraChuoi(nhaXuatBan, "NXB");
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = kiemTraChuoi(maSach, "Ma");
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public void setTieuDe(String tieuDe) {
        this.tieuDe = kiemTraChuoi(tieuDe, "Tieu de");
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = kiemTraChuoi(tacGia, "Tac gia");
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = kiemTraNgayNhap(ngayNhap);
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = kiemTraChuoi(nhaXuatBan, "NXB");
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        this.namXuatBan = kiemTraNamXuatBan(namXuatBan);
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = kiemTraSoLuong(soLuong);
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = kiemTraDonGia(donGia);
    }

    protected static String nhapChuoi(Scanner scanner, String nhan) {
        System.out.print(nhan + ": ");
        return scanner.nextLine().strip();
    }

    public void nhap(Scanner scanner) {
        setMaSach(nhapChuoi(scanner, "Ma sach"));
        setTieuDe(nhapChuoi(scanner, "Tieu de"));
        setTacGia(nhapChuoi(scanner, "Tac gia"));
        setNamXuatBan(Integer.parseInt(nhapChuoi(scanner, "Nam xuat ban")));
        setSoLuong(Integer.parseInt(nhapChuoi(scanner, "So luong")));
        setNgayNhap(nhapChuoi(scanner, "Ngay nhap (dd/MM/yyyy)"));
        setDonGia(Double.parseDouble(nhapChuoi(scanner, "Don gia")));
        setNhaXuatBan(nhapChuoi(scanner, "Nha xuat ban"));
    }

    public void hienThiThongTin() {
        System.out.println(thongTinChung());
    }

    static String kiemTraChuoi(String s, String ten) {
        if (s == null || s.isBlank() || s.contains("|") || s.contains("\n") || s.contains("\r"))
            throw new IllegalArgumentException(ten + " khong duoc rong, xuong dong hoac chua |");
        return s.strip();
    }

    private static String kiemTraNgayNhap(String ngayNhap) {
        try {
            return LocalDate.parse(kiemTraChuoi(ngayNhap, "Ngay"), DINH_DANG).format(DINH_DANG);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Ngay nhap khong hop le (dd/MM/yyyy).", e);
        }
    }

    private static int kiemTraNamXuatBan(int namXuatBan) {
        if (namXuatBan < 1500 || namXuatBan > Year.now().getValue())
            throw new IllegalArgumentException("Nam xuat ban phai tu 1500 den nam hien tai.");
        return namXuatBan;
    }

    private static int kiemTraSoLuong(int soLuong) {
        if (soLuong < 0) throw new IllegalArgumentException("So luong khong duoc am.");
        return soLuong;
    }

    private static double kiemTraDonGia(double donGia) {
        if (!Double.isFinite(donGia) || donGia <= 0)
            throw new IllegalArgumentException("Don gia phai la so duong huu han.");
        return donGia;
    }

    public String phanLoaiGia() {
        if (donGia < 50000) return "thap";
        if (donGia <= 100000) return "trung binh";
        if (donGia <= 200000) return "cao";
        return "dac biet";
    }

    public String phanLoaiTonKho() {
        if (soLuong == 0) return "het sach";
        if (soLuong <= 5) return "sap het";
        if (soLuong <= 20) return "con it";
        return "con nhieu";
    }

    public double tinhGiaTriNhapKho() { return donGia * soLuong; }
    public double tinhPhiVanChuyen() { return tinhGiaTriNhapKho() * 0.05; }
    public double tinhTongTienNhap() { return tinhGiaTriNhapKho() + tinhPhiVanChuyen(); }

    @Override
    public abstract void tinhThanhTien();

    private String thongTinChung() {
        return String.format("%s | %s | Tac gia: %s | Nam: %d | NXB: %s | Nhap: %s%n" +
                "  Gia: %.2f (%s) | SL: %d (%s) | Thanh tien: %.2f%n" +
                "  Gia tri goc: %.2f | Van chuyen: %.2f | Tong nhap: %.2f",
                maSach, tieuDe, tacGia, namXuatBan, nhaXuatBan, ngayNhap,
                donGia, phanLoaiGia(), soLuong, phanLoaiTonKho(), getThanhTien(),
                tinhGiaTriNhapKho(), tinhPhiVanChuyen(), tinhTongTienNhap());
    }

    @Override
    public String toString() {
        return thongTinChung();
    }
}
