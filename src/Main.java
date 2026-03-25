import java.sql.Connection;
import java.sql.SQLException;
import java.sql.CallableStatement;
import DBcontext.DBContext;

public class Main {
    public static void main(String []args) throws SQLException {
        Connection conn = DBContext.getConnection();
        try {
            conn.setAutoCommit(false);
            CallableStatement cs1 = conn.prepareCall("{call sp_UpdateBalance(?, ?)}");
            cs1.setInt(1, 1);
            cs1.setDouble(2, -100.0);
            cs1.execute();
            CallableStatement cs2 = conn.prepareCall("{call sp_UpdateBalance(?, ?)}");
            cs2.setInt(1, 2);
            cs2.setDouble(2, 100.0);
            cs2.execute();
            conn.commit();
            System.out.println("chuyển khoản thành công");
        } catch (SQLException e) {
            conn.rollback();
            System.out.println("Có lỗi xảy ra");
            e.printStackTrace();
        } finally {
            conn.close();
        }
    }
}