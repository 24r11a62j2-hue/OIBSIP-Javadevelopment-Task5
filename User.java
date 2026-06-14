import java.sql.*;
import java.util.Scanner;

public class User {

    static Scanner sc = new Scanner(System.in);

    public static void searchBook() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Title: ");
            String title = sc.nextLine();

            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT * FROM books WHERE title LIKE ?");

            ps.setString(1, "%" + title + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("book_id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("author"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}