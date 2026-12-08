package Tuan;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Sach> dsSach = new ArrayList<>();

        System.out.print("Nhập số lượng sách trong thư viện: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // nuốt ký tự xuống dòng sau nextInt()

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập cuốn sách thứ " + (i + 1) + " ---");
            System.out.print("Loại sách (1: Sách giáo khoa, 2: Sách tham khảo): ");
            int loai = scanner.nextInt();
            scanner.nextLine(); // nuốt ký tự xuống dòng

            System.out.print("Mã sách: ");
            String maSach = scanner.nextLine();
            System.out.print("Ngày nhập: ");
            String ngayNhap = scanner.nextLine();
            System.out.print("Đơn giá: ");
            double donGia = scanner.nextDouble();
            System.out.print("Số lượng: ");
            int soLuong = scanner.nextInt();
            scanner.nextLine(); // nuốt ký tự xuống dòng
            System.out.print("Nhà xuất bản: ");
            String nhaXuatBan = scanner.nextLine();

            if (loai == 1) {
                System.out.print("Tình trạng (mới/cũ): ");
                String tinhTrang = scanner.nextLine();
                dsSach.add(new SachGiaoKhoa(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrang));
            } else {
                System.out.print("Thuế: ");
                double thue = scanner.nextDouble();
                scanner.nextLine(); // nuốt ký tự xuống dòng
                dsSach.add(new SachThamKhao(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, thue));
            }
        }

        double tongTienTatCa = 0;
        System.out.println("\n=== DANH SÁCH SÁCH TRONG THƯ VIỆN ===");
        for (Sach s : dsSach) {
            s.xuat();
            tongTienTatCa += s.tinhThanhTien();
        }

        System.out.println("\nTổng tiền của tất cả các cuốn sách trong thư viện: " + tongTienTatCa);
    }
}
