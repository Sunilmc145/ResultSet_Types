package RaghuSir.ResultSet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class InsensitiveReadOnly {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "scott", "tiger");

        Statement st = con.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);

        ResultSet rs = st.executeQuery("SELECT * FROM EMPLOYEES");

        rs.last();
        System.out.println("Last Employee: "+rs.getString("FIRST_NAME"));

        rs.first();
        System.out.println("First Employee: "+rs.getString("FIRST_NAME"));

        rs.beforeFirst();
        System.out.println("Cursor moves to before first row");

        rs.close();
        st.close();
        con.close();
    }
}
