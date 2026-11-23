import java.util.Scanner;

public abstract class Sach {
    protected String maSach;
    protected String ngayNhap; // dinh dang: dd/MM/yyyy
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        this.maSach = sc.nextLine();
        System.out.print("Nhap ngay nhap (ngay/thang/nam): ");
        this.ngayNhap = sc.nextLine();
        System.out.print("Nhap don gia: ");
        this.donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong: ");
        this.soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap nha xuat ban: ");
        this.nhaXuatBan = sc.nextLine();
    }

    public void xuat() {
        System.out.printf("Ma: %-8s | Ngay nhap: %-10s | Don gia: %-10.2f | SL: %-4d | NXB: %-15s | Thanh tien: %-12.2f",
                maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhThanhTien());
    }

    public abstract double tinhThanhTien();

    public double getDonGia() {
        return donGia;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }
}