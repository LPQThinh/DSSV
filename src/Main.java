import java.text.SimpleDateFormat;
import java.util.Scanner;
import java.util.Date;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        SinhVienDAO dao = new SinhVienDAO();

        while (true) {

            System.out.println("===== MENU =====");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Xoa sinh vien");
            System.out.println("3. Sua sinh vien");
            System.out.println("4. Tat ca sinh vien");
            System.out.println("5. Sinh vien theo lop");
            System.out.println("6. Sinh vien theo nganh");
            System.out.println("7. Sap xep theo diem");
            System.out.println("8. Sinh vien theo thang sinh");
            System.out.println("9. Thoat");

            int chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {

                case 1:

                    System.out.print("Ma SV: ");
                    String mssv = sc.nextLine();

                    System.out.print("Ho ten: ");
                    String hoten = sc.nextLine();

                    System.out.print("Ngay sinh (yyyy-MM-dd): ");
                    String ns = sc.nextLine();

                    System.out.print("Nganh (CNTT/KTPM): ");
                    String nganh = sc.nextLine();

                    System.out.print("Diem TB: ");
                    float diem = sc.nextFloat();
                    sc.nextLine();

                    System.out.print("Lop: ");
                    String lop = sc.nextLine();

                    Date ngaysinh = new SimpleDateFormat("yyyy-MM-dd").parse(ns);

                    SinhVien sv = new SinhVien(mssv, hoten, ngaysinh, nganh, diem, lop);

                    dao.themSinhVien(sv);

                    break;

                case 2:

                    System.out.print("Nhap MSSV can xoa: ");
                    String masv = sc.nextLine();

                    dao.xoaSinhVien(masv);

                    break;

                case 3:

                    System.out.print("Nhap MSSV: ");
                    String m = sc.nextLine();

                    System.out.print("Ho ten: ");
                    String h = sc.nextLine();

                    System.out.print("Ngay sinh (yyyy-MM-dd): ");
                    String ns2 = sc.nextLine();

                    System.out.print("Nganh: ");
                    String ng = sc.nextLine();

                    System.out.print("Diem TB: ");
                    float d = sc.nextFloat();
                    sc.nextLine();

                    System.out.print("Lop: ");
                    String l = sc.nextLine();

                    Date ngay = new SimpleDateFormat("yyyy-MM-dd").parse(ns2);

                    SinhVien sv2 = new SinhVien(m, h, ngay, ng, d, l);

                    dao.suaSinhVien(sv2);

                    break;

                case 4:

                    dao.tatCaSinhVien();

                    break;

                case 5:

                    System.out.print("Nhap lop: ");
                    String lopSV = sc.nextLine();

                    dao.sinhVienTheoLop(lopSV);

                    break;

                case 6:

                    System.out.print("Nhap nganh: ");
                    String nganhSV = sc.nextLine();

                    dao.sinhVienTheoNganh(nganhSV);

                    break;

                case 7:

                    dao.sapXepDiem();

                    break;

                case 8:

                    System.out.print("Nhap thang sinh: ");
                    int thang = sc.nextInt();

                    dao.sinhVienTheoThang(thang);

                    break;

                case 9:

                    System.out.println("Thoat chuong trinh");
                    return;

                default:

                    System.out.println("Lua chon khong hop le");

            }

        }
    }
}