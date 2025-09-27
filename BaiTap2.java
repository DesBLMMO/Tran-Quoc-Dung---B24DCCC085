import java.util.*;

interface GuiEmail {
    void guiEmail(String den, String tieuDe, String noiDung);
}

interface LapTrinhVien {
    void lapTrinh(String tinhNang);
}

interface NhanVienBanHang {
    void banHang(String sanPham, int soLuong);
}


abstract class NhanVien {
    protected String ten;
    protected int tuoi;

    public NhanVien(String ten, int tuoi) {
        this.ten = ten;
        this.tuoi = tuoi;
    }

    @Override
    public String toString() {
        return ten + " (" + tuoi + ")";
    }
}


class NhanVienVanPhong extends NhanVien implements GuiEmail {
    public NhanVienVanPhong(String ten, int tuoi) { super(ten, tuoi); }

    @Override
    public void guiEmail(String den, String tieuDe, String noiDung) {
        System.out.printf("[VP] %s gửi email tới %s | %s: %s\n", ten, den, tieuDe, noiDung);
    }
}

class NhanVienKyThuat extends NhanVien implements GuiEmail, LapTrinhVien {
    public NhanVienKyThuat(String ten, int tuoi) { super(ten, tuoi); }

    @Override
    public void guiEmail(String den, String tieuDe, String noiDung) {
        System.out.printf("[KT] %s gửi email tới %s | %s: %s\n", ten, den, tieuDe, noiDung);
    }

    @Override
    public void lapTrinh(String tinhNang) {
        System.out.printf("[KT] %s đang lập trình: %s\n", ten, tinhNang);
    }
}

class NhanVienBanHangThuc extends NhanVien implements GuiEmail, NhanVienBanHang {
    public NhanVienBanHangThuc(String ten, int tuoi) { super(ten, tuoi); }

    @Override
    public void guiEmail(String den, String tieuDe, String noiDung) {
        System.out.printf("[BH] %s gửi email tới %s | %s: %s\n", ten, den, tieuDe, noiDung);
    }

    @Override
    public void banHang(String sanPham, int soLuong) {
        System.out.printf("[BH] %s bán %d sản phẩm: %s\n", ten, soLuong, sanPham);
    }
}


public class BaiTap2 {
    public static void main(String[] args) {
        List<NhanVien> ds = List.of(
            new NhanVienVanPhong("Nguyễn Văn A", 28),
            new NhanVienKyThuat("Trần Thị B", 26),
            new NhanVienBanHangThuc("Lê Văn C", 30)
        );

        System.out.println(" GỬI EMAIL ");
        for (NhanVien nv : ds) if (nv instanceof GuiEmail e) e.guiEmail("khach@cty.com", "Chào", "Nội dung");

        System.out.println("\nLẬP TRÌNH");
        for (NhanVien nv : ds) if (nv instanceof LapTrinhVien lt) lt.lapTrinh("Thanh toán online");

        System.out.println("\nBÁN HÀNG ");
        for (NhanVien nv : ds) if (nv instanceof NhanVienBanHang bh) bh.banHang("Gói Premium", 3);
    }
}
