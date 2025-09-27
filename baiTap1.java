import java.util.*;


abstract class NhanVien {
    protected String ten;
    protected int tuoi;

    public NhanVien(String ten, int tuoi) {
        this.ten = ten;
        this.tuoi = tuoi;
    }


    public abstract double luong();

    @Override
    public String toString() {
        return ten + " (" + tuoi + ") - Lương: " + String.format("%.2f", luong());
    }
}


class NhanVienVP extends NhanVien {
    public static final double LUONG_MOI_NGAY = 100.0;
    private int ngayLam;

    public NhanVienVP(String ten, int tuoi, int ngayLam) {
        super(ten, tuoi);
        this.ngayLam = ngayLam;
    }

    @Override
    public double luong() {
        return ngayLam * LUONG_MOI_NGAY;
    }

    @Override
    public String toString() {
        return String.format("[VP ] %-20s | Tuổi: %2d | Ngày: %3d | Lương: %.2f", ten, tuoi, ngayLam, luong());
    }
}


class NhanVienKT extends NhanVien {
    private int gioLam;
    private double congGio;

    public NhanVienKT(String ten, int tuoi, int gioLam, double congGio) {
        super(ten, tuoi);
        this.gioLam = gioLam;
        this.congGio = congGio;
    }

    @Override
    public double luong() {
        return gioLam * congGio;
    }

    @Override
    public String toString() {
        return String.format("[KT ] %-20s | Tuổi: %2d | Giờ: %3d |  Lương: %.2f", 
                ten, tuoi, gioLam, luong());
    }
}

public class baiTap1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(nextLineTrim(sc));
        List<NhanVien> ds = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String chucVu = nextLineTrim(sc).toUpperCase(); 
            String ten = nextLineTrim(sc);
            int tuoi = Integer.parseInt(nextLineTrim(sc));

            if (chucVu.equals("VP")) {
                int ngay = Integer.parseInt(nextLineTrim(sc));
                ds.add(new NhanVienVP(ten, tuoi, ngay));
            } else if (chucVu.equals("KT")) {
                int gio = Integer.parseInt(nextLineTrim(sc));
                double cong = Double.parseDouble(nextLineTrim(sc));
                ds.add(new NhanVienKT(ten, tuoi, gio, cong));
            } else {
                System.err.println("không hợp lệ: " + chucVu);
                
            }
        }


    }

    private static String nextLineTrim(Scanner sc) {
        String s;
        do {
            s = sc.nextLine();
            if (s == null) return "";
            s = s.trim();
        } while (s.isEmpty());
        return s;
    }
}
