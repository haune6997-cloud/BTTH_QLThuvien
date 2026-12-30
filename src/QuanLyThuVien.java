import java.io.File;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class QuanLyThuVien {
    private static final File FILE_SACH = new File("SACH.TXT");

    static int nhapSoNguyen(Scanner scanner, String nhan) {
        return Integer.parseInt(Sach.nhapChuoi(scanner, nhan));
    }

    private static Sach nhapSach(Scanner scanner) {
        int loai = nhapSoNguyen(scanner, "Loai (1. SGK, 2. STK)");
        Sach sach;
        switch (loai) {
            case 1:
                sach = new SachGiaoKhoa();
                break;
            case 2:
                sach = new SachThamKhao();
                break;
            default:
                throw new IllegalArgumentException("Chi chon 1 hoac 2.");
        }
        sach.nhap(scanner);
        return sach;
    }

    private static void nhapDanhSach(Scanner scanner, DSSach danhSach) {
        int n = nhapSoNguyen(scanner, "So dau sach can them");
        if (n <= 0) throw new IllegalArgumentException("Can nhap it nhat 1 dau sach.");
        for (int i = 0; i < n; i++) {
            System.out.println("Sach thu " + (i + 1));
            try {
                danhSach.themSach(nhapSach(scanner));
                System.out.println("Da them.");
            } catch (IllegalArgumentException e) {
                System.out.println("Du lieu sai: " + e.getMessage());
                if (!Sach.nhapChuoi(scanner, "Nhap lai sach nay? (y/n)").equalsIgnoreCase("y")) return;
                i--;
            }
        }
    }

    public static void main(String[] args) {
        DSSach danhSach = new DSSach();
        try {
            System.out.println("Da doc " + danhSach.docFile(FILE_SACH) + " dau sach.");
        } catch (IOException e) {
            System.out.println("Khong doc duoc " + FILE_SACH.getAbsolutePath() + ": " + e.getMessage());
        }
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n===== QUAN LY THU VIEN =====");
                System.out.println("1. Them sach        2. Hien thi         3. Tong so luong va tien");
                System.out.println("4. Gia TB cua STK   5. SGK theo NXB     6. Tim theo ma");
                System.out.println("7. Sua sach         8. Xoa sach         9. Ghi SACH.TXT");
                System.out.println("10. Doc SACH.TXT    0. Thoat");
                try {
                    switch (nhapSoNguyen(scanner, "Chon")) {
                        case 0: return;
                        case 1: nhapDanhSach(scanner, danhSach); break;
                        case 2: danhSach.hienThiDanhSach(); break;
                        case 3: danhSach.thongKe(); break;
                        case 4:
                            double trungBinh = danhSach.trungBinhDonGiaSTK();
                            if (trungBinh == 0) {
                                System.out.println("Chua co sach tham khao.");
                            } else {
                                System.out.printf("Trung binh don gia: %.2f%n", trungBinh);
                            }
                            break;
                        case 5: danhSach.xuatSGKTheoNXB(Sach.nhapChuoi(scanner, "NXB")); break;
                        case 6: danhSach.timKiemSach(Sach.nhapChuoi(scanner, "Ma")).hienThiThongTin(); break;
                        case 7:
                            String ma = Sach.nhapChuoi(scanner, "Ma can sua");
                            danhSach.timKiemSach(ma).hienThiThongTin();
                            danhSach.suaSach(ma, nhapSach(scanner));
                            System.out.println("Da sua.");
                            break;
                        case 8:
                            danhSach.xoaSach(Sach.nhapChuoi(scanner, "Ma can xoa"));
                            System.out.println("Da xoa.");
                            break;
                        case 9:
                            if (Sach.nhapChuoi(scanner, "Ghi de SACH.TXT? (y/n)").equalsIgnoreCase("y")) {
                                danhSach.ghiFile(FILE_SACH);
                                System.out.println("Da ghi SACH.TXT.");
                            }
                            break;
                        case 10:
                            if (Sach.nhapChuoi(scanner, "Thay danh sach bang SACH.TXT? (y/n)").equalsIgnoreCase("y"))
                                System.out.println("Da doc " + danhSach.docFile(FILE_SACH) + " dau sach.");
                            break;
                        default: System.out.println("Khong co chuc nang nay.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Sai dinh dang so.");
                } catch (IllegalArgumentException | BookNotFoundException | IOException e) {
                    System.out.println("Loi: " + e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("Da het du lieu nhap.");
        }
    }
}
