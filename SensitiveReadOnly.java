package RaghuSir.ResultSet;

import java.sql.*;

public class SensitiveReadOnly {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:orcl", "scott", "tiger");

        Statement st = con.createStatement(
                ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_READ_ONLY);

        ResultSet rs = st.executeQuery("SELECT EMPLOYEE_ID, FIRST_NAME FROM EMPLOYEES");

        rs.last();
        System.out.println("Last Employee: " + rs.getString("FIRST_NAME"));

        rs.first();
        System.out.println("First Employee: " + rs.getString("FIRST_NAME"));

        rs.beforeFirst();
        System.out.println("Moved to before first row");

        rs.close();
        st.close();
        con.close();
    }
}
