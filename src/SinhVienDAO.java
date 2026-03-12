import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SinhVienDAO {

    public void themSinhVien(SinhVien sv) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO sinhvien VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, sv.mssv);
            ps.setString(2, sv.hoten);
            ps.setDate(3, new java.sql.Date(sv.ngaysinh.getTime()));
            ps.setString(4, sv.nganh);
            ps.setFloat(5, sv.diemTB);
            ps.setString(6, sv.lop);

            ps.executeUpdate();

            System.out.println("Thêm thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void xoaSinhVien(String mssv) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM sinhvien WHERE mssv=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, mssv);

            ps.executeUpdate();

            System.out.println("Xoa thanh cong!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void suaSinhVien(SinhVien sv) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE sinhvien SET hoten=?, ngaysinh=?, nganh=?, diemTB=?, lop=? WHERE mssv=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, sv.hoten);
            ps.setDate(2, new java.sql.Date(sv.ngaysinh.getTime()));
            ps.setString(3, sv.nganh);
            ps.setFloat(4, sv.diemTB);
            ps.setString(5, sv.lop);
            ps.setString(6, sv.mssv);

            ps.executeUpdate();

            System.out.println("Sua thanh cong!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void tatCaSinhVien() {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM sinhvien";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getString("mssv") + " | "
                        + rs.getString("hoten") + " | "
                        + rs.getDate("ngaysinh") + " | "
                        + rs.getString("nganh") + " | "
                        + rs.getFloat("diemTB") + " | "
                        + rs.getString("lop")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sinhVienTheoLop(String lop) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM sinhvien WHERE lop=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, lop);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getString("mssv") + " | "
                        + rs.getString("hoten") + " | "
                        + rs.getDate("ngaysinh") + " | "
                        + rs.getString("nganh") + " | "
                        + rs.getFloat("diemTB") + " | "
                        + rs.getString("lop")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sinhVienTheoNganh(String nganh) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM sinhvien WHERE nganh=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nganh);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getString("mssv") + " | "
                        + rs.getString("hoten") + " | "
                        + rs.getDate("ngaysinh") + " | "
                        + rs.getString("nganh") + " | "
                        + rs.getFloat("diemTB") + " | "
                        + rs.getString("lop")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sapXepDiem() {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM sinhvien ORDER BY diemTB DESC";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getString("mssv") + " | "
                        + rs.getString("hoten") + " | "
                        + rs.getDate("ngaysinh") + " | "
                        + rs.getString("nganh") + " | "
                        + rs.getFloat("diemTB") + " | "
                        + rs.getString("lop")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sinhVienTheoThang(int thang) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM sinhvien WHERE MONTH(ngaysinh)=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, thang);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getString("mssv") + " | "
                        + rs.getString("hoten") + " | "
                        + rs.getDate("ngaysinh") + " | "
                        + rs.getString("nganh") + " | "
                        + rs.getFloat("diemTB") + " | "
                        + rs.getString("lop")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}