package db;

import java.sql.*;

public class DBUtility {

    private static final String URL = "jdbc:postgresql://localhost:5432/QuanLyPhim?escapeSyntaxCallMode=callIfNoReturn";
    private static final String USER = "postgres";
    private static final String PASS = "12345678";

    public static Connection getConnection() {
        Connection con = null;
        try {
            // Nạp lớp thư viện
            Class.forName("org.postgresql.Driver");
            // Mở kết nối
            con = DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Không tìm thấy Driver: ", e);
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi kết nối DB: ", e);
        }
        return con;
    }

    public static void closeAll(Connection con, PreparedStatement ps, ResultSet rs) {
        // 1. Đóng ResultSet trước
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                throw new RuntimeException("Lỗi đóng ResultSet: ", e);
            }
        }

        // 2. Đóng PreparedStatement
        if (ps != null) {
            try {
                ps.close();
            } catch (SQLException e) {
                throw new RuntimeException("Lỗi đóng PreparedStatement: ", e);
            }
        }

        // 3. Đóng Connection cuối cùng
        if (con != null) {
            try {
                con.close();
            } catch (SQLException e) {
                throw new RuntimeException("Lỗi đóng Connection: ", e);
            }
        }
    }

    // Hàm main để test thử xem kết nối thành công chưa (như ảnh em đang viết dở)
    public static void main(String[] args) {
        Connection testCon = getConnection();

        if (testCon != null) {
            System.out.println("Kết nối PostgreSQL thành công!");
            // Đóng kết nối: Truyền testCon vào, 2 cái kia không có thì truyền null
            closeAll(testCon, null, null);
        }
    }
}
