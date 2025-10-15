package RaghuSir.ResultSet;

import java.sql.*;

public class ForwardOnlyUpdatable {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:orcl", "scott", "tiger");

        Statement st = con.createStatement(
                ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_UPDATABLE);

        ResultSet rs = st.executeQuery("SELECT EMPLOYEE_ID, FIRST_NAME FROM EMPLOYEES");

        while (rs.next()) {
            String oldName = rs.getString("FIRST_NAME");
            System.out.println("Old Name: " + oldName);

            rs.updateString("FIRST_NAME", oldName + "_UPDATED");
            rs.updateRow();

            System.out.println("Updated Name: " + oldName + "_UPDATED");
        }

        rs.close();
        st.close();
        con.close();
    }
}
