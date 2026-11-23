import java.util.ArrayList;
import java.util.Scanner;
public class QuanLyThuVien {
    private static ArrayList<Sach> danhSachSach = new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int chon;
        do {
            System.out.println("\n===== CHUONG TRINH QUAN LY SACH THU VIEN =====");
            System.out.println("1. Nhap danh sach sach (SGK / Sach tham khao)");
            System.out.println("2. Xuat danh sach cac loai sach");
            System.out.println("3. Tinh tong thanh tien cho tung loai sach");
            System.out.println("4. Tinh trung binh cong don gia cac sach tham khao");
            System.out.println("5. Xuat sach giao khoa cua nha xuat ban X");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    nhapDanhSach(sc);
                    break;
                case 2:
                    xuatDanhSach();
                    break;
                case 3:
                    tinhTongThanhTienTungLoai();
                    break;
                case 4:
                    tinhTrungBinhCongDonGiaSTK();
                    break;
                case 5:
                    xuatSGKTheoNXB(sc);
                    break;
                case 0:
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
        sc.close();
    }
    public static void nhapDanhSach(Scanner sc) {
        System.out.print("Nhap so luong sach can them: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap thong tin sach thu " + (i + 1) + " ---");
            System.out.println("1. Sach giao khoa");
            System.out.println("2. Sach tham khao");
            System.out.print("Chon loai sach: ");
            int loai = Integer.parseInt(sc.nextLine());

            Sach sach;
            if (loai == 1) {
                sach = new SachGiaoKhoa();
            } else {
                sach = new SachThamKhao();
            }
            sach.nhap(sc);
            danhSachSach.add(sach);
        }
    }
    public static void xuatDanhSach() {
        if (danhSachSach.isEmpty()) {
            System.out.println("Danh sach sach dang trong.");
            return;
        }
        System.out.println("\n--- DANH SACH CAC LOAI SACH ---");
        for (Sach s : danhSachSach) {
            s.xuat();
        }
    }
    public static void tinhTongThanhTienTungLoai() {
        double tongSGK = 0;
        double tongSTK = 0;

        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.tinhThanhTien();
            }
        }
        System.out.printf("Tong thanh tien Sach Giao Khoa: %.2f%n", tongSGK);
        System.out.printf("Tong thanh tien Sach Tham Khao: %.2f%n", tongSTK);
    }
    public static void tinhTrungBinhCongDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;

        for (Sach s : danhSachSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            System.out.println("Khong co sach tham khao nao de tinh trung binh cong don gia.");
        } else {
            System.out.printf("Trung binh cong don gia sach tham khao: %.2f%n", tongDonGia / dem);
        }
    }
    public static void xuatSGKTheoNXB(Scanner sc) {
        System.out.print("Nhap ten nha xuat ban X can tim: ");
        String nxbX = sc.nextLine().trim();
        boolean timThay = false;

        System.out.println("\n--- SACH GIAO KHOA CUA NXB: " + nxbX + " ---");
        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbX)) {
                s.xuat();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa nao cua nha xuat ban \"" + nxbX + "\".");
        }
    }
}