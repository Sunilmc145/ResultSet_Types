package RaghuSir.ResultSet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SensitiveUpdatable {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "scott", "tiger");

        Statement st = con.createStatement(
                ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);

        ResultSet rs = st.executeQuery("SELECT GRADE, LOSAL, HISAL FROM SALGRADE");

        rs.absolute(2);
        System.out.println("Old LOSAL: "+rs.getInt("LOSAL"));

        rs.updateInt("LOSAL", rs.getInt("LOSAL") + 300);

        rs.updateRow();
        System.out.println("Updated succesfully");

        rs.close();
        st.close();
        con.close();
    }
}
