import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class DSSach {
    private final ArrayList<Sach> danhSach = new ArrayList<>();

    private int timViTriTheoMa(String maSach) {
        String key = Sach.kiemTraChuoi(maSach, "Ma sach");
        for (int i = 0; i < danhSach.size(); i++)
            if (danhSach.get(i).getMaSach().equalsIgnoreCase(key)) return i;
        return -1;
    }

    public void themSach(Sach s) {
        if (s == null || timViTriTheoMa(s.getMaSach()) >= 0)
            throw new IllegalArgumentException("Sach rong hoac trung ma.");
        danhSach.add(s);
    }

    public void themSach(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong,
                         String ngayNhap, double donGia, String nhaXuatBan, double thue) {
        themSach(new SachThamKhao(maSach, tieuDe, tacGia, namXuatBan, soLuong, ngayNhap, donGia, nhaXuatBan, thue));
    }

    public void themSach(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong,
                         String ngayNhap, double donGia, String nhaXuatBan, String tinhTrangMoiCu) {
        themSach(new SachGiaoKhoa(maSach, tieuDe, tacGia, namXuatBan, soLuong, ngayNhap, donGia, nhaXuatBan, tinhTrangMoiCu));
    }

    public Sach timKiemSach(String maSach) throws BookNotFoundException {
        int i = timViTriTheoMa(maSach);
        if (i < 0) throw new BookNotFoundException(maSach);
        return danhSach.get(i);
    }

    public void xoaSach(String maSach) throws BookNotFoundException {
        danhSach.remove(timKiemSach(maSach));
    }

    public void suaSach(String maSach, Sach moi) throws BookNotFoundException {
        Sach cu = timKiemSach(maSach);
        int i = timViTriTheoMa(moi.getMaSach());
        if (i >= 0 && danhSach.get(i) != cu)
            throw new IllegalArgumentException("Trung ma sach.");
        danhSach.set(danhSach.indexOf(cu), moi);
    }

    public void hienThiDanhSach() {
        if (danhSach.isEmpty()) System.out.println("Danh sach trong.");
        for (Sach s : danhSach) s.hienThiThongTin();
    }

    public void xuatSGKTheoNXB(String nxb) {
        boolean coSach = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb.strip())) {
                s.hienThiThongTin();
                coSach = true;
            }
        }
        if (!coSach) System.out.println("Khong co SGK cua NXB nay.");
    }

    public long tinhTongSoLuong() {
        long tong = 0;
        for (Sach s : danhSach) tong += s.getSoLuong();
        return tong;
    }

    public double tinhTongThanhTien(Class<? extends Sach> loai) {
        double tong = 0;
        for (Sach s : danhSach)
            if (loai.isInstance(s)) tong += s.getThanhTien();
        return tong;
    }

    public double trungBinhDonGiaSTK() {
        double tong = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            return 0;
        }
        return tong / dem;
    }

    public int timSoLuongLonNhat() {
        int max = 0;
        for (Sach s : danhSach) max = Math.max(max, s.getSoLuong());
        return max;
    }

    public void thongKe() {
        if (!danhSach.isEmpty()) {
            int max = timSoLuongLonNhat();
            System.out.printf("So luong lon nhat: %d cuon/dau sach%n", max);
            for (Sach s : danhSach)
                if (s.getSoLuong() == max)
                    System.out.println("  " + s.getMaSach() + " | " + s.getTieuDe());
        }
        double goc = 0;
        for (Sach s : danhSach) goc += s.tinhGiaTriNhapKho();
        System.out.printf("Tong SL: %d | Tong gia tri goc: %.2f%n", tinhTongSoLuong(), goc);
        System.out.printf("SGK: %.2f | STK: %.2f | Tong thanh tien: %.2f%n",
                tinhTongThanhTien(SachGiaoKhoa.class), tinhTongThanhTien(SachThamKhao.class),
                tinhTongThanhTien(Sach.class));
    }

    public void ghiFile(File file) throws IOException {
        try (BufferedWriter out = new BufferedWriter(new FileWriter(file, StandardCharsets.UTF_8))) {
            for (Sach s : danhSach) {
                boolean sgk = s instanceof SachGiaoKhoa;
                String rieng = sgk ? ((SachGiaoKhoa) s).getTinhTrangMoiCu()
                        : Double.toString(((SachThamKhao) s).getThue());
                out.write(String.join("|", sgk ? "SGK" : "STK", s.getMaSach(), s.getTieuDe(),
                        s.getTacGia(), Integer.toString(s.getNamXuatBan()), Integer.toString(s.getSoLuong()),
                        s.getNgayNhap(), Double.toString(s.getDonGia()), s.getNhaXuatBan(), rieng));
                out.newLine();
            }
        }
    }

    private void themSachTuDongDuLieu(String dong) {
        String[] p = dong.split("\\|", -1);
        if (p.length != 10) throw new IllegalArgumentException("Can dung 10 truong.");
        int nam = Integer.parseInt(p[4]);
        int sl = Integer.parseInt(p[5]);
        double gia = Double.parseDouble(p[7]);
        switch (p[0]) {
            case "SGK":
                themSach(p[1], p[2], p[3], nam, sl, p[6], gia, p[8], p[9]);
                break;
            case "STK":
                themSach(p[1], p[2], p[3], nam, sl, p[6], gia, p[8], Double.parseDouble(p[9]));
                break;
            default: throw new IllegalArgumentException("Loai sach khong hop le.");
        }
    }

    public int docFile(File file) throws IOException {
        DSSach tam = new DSSach();
        try (BufferedReader in = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String dong;
            int soDong = 0;
            while ((dong = in.readLine()) != null) {
                soDong++;
                try {
                    tam.themSachTuDongDuLieu(dong);
                } catch (IllegalArgumentException e) {
                    throw new IOException("Dong " + soDong + ": " + e.getMessage(), e);
                }
            }
        }
        danhSach.clear();
        danhSach.addAll(tam.danhSach);
        return danhSach.size();
    }
}
