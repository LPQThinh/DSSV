import java.util.Date;

public class SinhVien {

    public String mssv;
    public String hoten;
    public Date ngaysinh;
    public String nganh;
    public float diemTB;
    public String lop;

    public SinhVien(String mssv, String hoten, Date ngaysinh, String nganh, float diemTB, String lop) {
        this.mssv = mssv;
        this.hoten = hoten;
        this.ngaysinh = ngaysinh;
        this.nganh = nganh;
        this.diemTB = diemTB;
        this.lop = lop;
    }

}