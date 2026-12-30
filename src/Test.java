import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Year;

public class Test {
    private static void kiemTra(boolean dung, String noiDung) {
        if (!dung) throw new AssertionError(noiDung);
    }

    private static void phaiBaoLoi(Runnable thaoTac) {
        try {
            thaoTac.run();
            throw new AssertionError("Du lieu sai van duoc chap nhan");
        } catch (IllegalArgumentException expected) {
            System.out.println("Da bat loi: " + expected.getMessage());
        }
    }

    public static void main(String[] args) throws IOException, BookNotFoundException {
        DSSach ds = new DSSach();
        kiemTra(ds.trungBinhDonGiaSTK() == 0, "Danh sach rong");
        Sach sgk = new SachGiaoKhoa("G1", "Toan", "An", 2020, 2,
                "29/02/2024", 100000, "Giao duc", "cu");
        ds.themSach(sgk);
        kiemTra(ds.trungBinhDonGiaSTK() == 0, "Chi co sach giao khoa");
        ds.themSach("G2", "Van", "Lan", 2021, 5, "01/01/2024", 50000, "A", "moi");
        ds.themSach("T1", "Java", "Binh", 2022, 3, "01/01/2024", 120000, "B", 10000);
        ds.themSach("T2", "C", "Minh", 2022, 1, "01/01/2024", 60000, "B", 5000);
        ds.hienThiDanhSach();
        kiemTra(ds.timSoLuongLonNhat() == 5, "So luong lon nhat");
        sgk.tinhThanhTien();
        kiemTra(sgk.tinhTongTienNhap() == 210000 && sgk.tinhPhiVanChuyen() == 10000, "Nhap kho");
        kiemTra(ds.tinhTongSoLuong() == 11 && ds.tinhTongThanhTien(Sach.class) == 785000, "Tong");
        kiemTra(ds.tinhTongThanhTien(SachGiaoKhoa.class) == 350000, "SGK");
        kiemTra(ds.tinhTongThanhTien(SachThamKhao.class) == 435000, "STK");
        kiemTra(ds.trungBinhDonGiaSTK() == 90000, "Trung binh");
        phaiBaoLoi(() -> ds.themSach(sgk));
        phaiBaoLoi(() -> sgk.setNamXuatBan(1499));
        phaiBaoLoi(() -> sgk.setNamXuatBan(Year.now().getValue() + 1));
        phaiBaoLoi(() -> sgk.setSoLuong(-1));
        phaiBaoLoi(() -> sgk.setDonGia(0));
        phaiBaoLoi(() -> sgk.setNgayNhap("29/02/2023"));
        phaiBaoLoi(() -> sgk.setDonGia(Double.NaN));

        File file = File.createTempFile("sach-test", ".txt");
        try {
            ds.ghiFile(file);
            DSSach banDoc = new DSSach();
            kiemTra(banDoc.docFile(file) == 4, "So dong");
            kiemTra(banDoc.timKiemSach("g1").toString().equals(sgk.toString()), "UTF-8");
            kiemTra(banDoc.tinhTongThanhTien(Sach.class) == 785000, "Doc lai");
            Files.writeString(file.toPath(), "SGK|X|A|B|2021|1|01/02/2024|100|C|cu\nsai");
            try {
                banDoc.docFile(file);
                throw new AssertionError("File sai");
            } catch (IOException e) {
                kiemTra(e.getMessage().contains("Dong 2") && banDoc.tinhTongSoLuong() == 11, "Doc loi");
            }
        } finally {
            Files.deleteIfExists(file.toPath());
        }

        ds.suaSach("G1", new SachThamKhao("T3", "Tin", "Mai", 1500, 0, "01/01/2024", 10, "A", 0));
        kiemTra(ds.timKiemSach("T3").getThanhTien() == 0, "Sua sach");
        ds.xoaSach("T3");
        try {
            ds.xoaSach("T3");
            throw new AssertionError("Xoa ma khong ton tai");
        } catch (BookNotFoundException expected) {
            System.out.println(expected.getMessage());
        }
        System.out.println("Tat ca kiem thu deu dat.");
    }
}
