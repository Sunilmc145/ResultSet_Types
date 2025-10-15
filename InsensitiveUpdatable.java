package RaghuSir.ResultSet;

import java.sql.*;

public class InsensitiveUpdatable {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:orcl", "scott", "tiger");

        Statement st = con.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);

        ResultSet rs = st.executeQuery("SELECT EMPLOYEE_ID, SALARY FROM EMPLOYEES");

        rs.absolute(1);
        int oldSalary = rs.getInt("SALARY");
        System.out.println("Old Salary: " + oldSalary);

        rs.updateInt("SALARY", oldSalary + 500);
        rs.updateRow();

        System.out.println("Salary updated to: " + (oldSalary + 500));

        rs.close();
        st.close();
        con.close();
    }
}
