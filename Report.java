import java.sql.*;

public class Report {

    public static void generate() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT COUNT(*) total FROM books");

            if (rs.next()) {

                System.out.println(
                        "Total Books : " +
                        rs.getInt("total"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}